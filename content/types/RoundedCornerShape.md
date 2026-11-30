---
api: RoundedCornerShape
summary: Rounded corners. The shape you create most often.
---

A shape with rounded corners. This is the one you will create most often.

```kotlin
RoundedCornerShape(8.dp)                  // all corners
RoundedCornerShape(percent = 50)          // pill or circle
RoundedCornerShape(topStart = 16.dp, bottomEnd = 16.dp)  // some corners
```

`start` is the left side in left-to-right languages, and the right side in right-to-left languages.
