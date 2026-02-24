# Box Layout: Profile Header + Overlay Card


# 1. What the App Does
This Android application demonstrates a Profile Header screen built using Jetpack Compose and Material 3 components. The screen features a Box-based header with a colored background and a circular avatar that sits on top. A Card is overlaid partially on the bottom of the header to create a classic “profile card” look. The card displays user information such as name, graduation year, major, minor, and includes interactive elements such as a Badge to indicate verified status and an AssistChip for editing the profile.


# 2. Screenshot of the Running App

<!-- <img width="400" height="750" alt="Screenshot_20260224_044908" src="https://github.com/user-attachments/assets/2e8d3b93-2eb8-47b4-8ca9-e10da0eb56f8" /> -->

<img width="400" height="750" alt="Screenshot_20260224_161435" src="https://github.com/user-attachments/assets/a2075342-735a-43e1-80ca-15cbb74e3ee1" />


# 3. Device / Emulator / SDK Version

- **Emulator Device:** Medium Phone API 36.1 (Android 16.0 ("Baklava"))      
- **Minimum SDK:** 26  
- **Target SDK:** 36


# 4. AI Disclosure

While working on this assignment, I utilized ChatGPT in several ways. ChatGPT helped me understand how to properly use Box layering and alignment to create the partial overlay effect. I initially struggled with positioning the avatar and ensuring the Card overlapped the header in a visually appealing way especially since my card kept covering marjority of the header and was not lining up the way I wanted it to. ChatGPT explained how modifiers components like align, offset, and zIndex could be combined to achieve the correct stacking order. I implementing its suggestion to use the offset to push the card down so that I could get the partial overlap effect. Chat also helped me realize that I had the wrong picture of what partial overlap would look like. ChatGPT helped me realize how to structure the content inside the Card using a Column with consistent spacing to avoid clutter, and how to get color the boxes/cards.


