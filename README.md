# Let My Display Sleep!
![Modrinth Downloads](https://img.shields.io/modrinth/dt/7A9o1cOK?logo=modrinth)
![Modrinth Version](https://img.shields.io/modrinth/v/7A9o1cOK)

A mod to let your display sleep again!

## What's the problem?

In Minecraft 26.3-snapshot-4, Minecraft changed the backend behind their game window. Instead of using GLFW, they switched to SDL. This change also makes it so that when Minecraft is open, your display will no longer be able to sleep.

This mod is very simple (literally 1 line of real code and 1 line of logging), telling SDL to allow the screensaver and sleep to work properly again.