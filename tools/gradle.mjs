// Runs the Gradle wrapper in samples/ with a JDK.
// Uses JAVA_HOME if set, otherwise the newest JBR bundled with the VS Code Kotlin extension.
import { spawnSync } from 'node:child_process';
import fs from 'node:fs';
import os from 'node:os';
import path from 'node:path';

const root = path.resolve(import.meta.dirname, '..');

function findJdk() {
  if (process.env.JAVA_HOME) return process.env.JAVA_HOME;
  const ext = path.join(os.homedir(), '.vscode', 'extensions');
  const dirs = fs.existsSync(ext) ? fs.readdirSync(ext).filter((d) => d.startsWith('jetbrains.kotlin-server-')) : [];
  const ver = (d) => (d.match(/(\d+)\.(\d+)\.(\d+)/) || []).slice(1).map(Number);
  dirs.sort((a, b) => {
    const x = ver(a), y = ver(b);
    for (let i = 0; i < 3; i++) if (x[i] !== y[i]) return (x[i] ?? 0) - (y[i] ?? 0);
    return 0;
  });
  for (const d of dirs.reverse()) {
    const jbr = path.join(ext, d, 'server', 'jbr');
    if (fs.existsSync(path.join(jbr, 'bin'))) return jbr;
  }
  console.error('No JDK found. Set JAVA_HOME to a JDK 17+.');
  process.exit(1);
}

const javaHome = findJdk();
const isWin = process.platform === 'win32';
const wrapper = path.join(root, 'samples', isWin ? 'gradlew.bat' : 'gradlew');
// .bat files need a shell on Windows; quote the path because it may contain spaces.
const res = spawnSync(isWin ? `"${wrapper}"` : wrapper,['--console=plain', ...process.argv.slice(2)], {
  cwd: path.join(root, 'samples'),
  stdio: 'inherit',
  shell: isWin,
  env: { ...process.env, JAVA_HOME: javaHome },
});
process.exit(res.status ?? 1);
