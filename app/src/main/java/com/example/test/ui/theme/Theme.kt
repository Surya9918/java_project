<!-- File: res/values/themes.xml (Default / Light Mode) -->
<resources xmlns:tools="http://schemas.android.com/tools">

<!-- Base application theme using Material 3 -->
<style name="Theme.ERPSystem" parent="Theme.Material3.DayNight.NoActionBar">

<!-- Primary brand color (e.g., for active navigation item, buttons) -->
<item name="colorPrimary">@color/blue_primary</item>
<item name="colorPrimaryVariant">@color/blue_dark</item>
<item name="colorOnPrimary">@color/white</item>

<!-- Secondary brand color (e.g., for secondary actions) -->
<item name="colorSecondary">@color/orange_accent</item>
<item name="colorSecondaryVariant">@color/orange_dark</item>
<item name="colorOnSecondary">@color/black</item>

<!-- Background colors for surfaces and screen background -->
<item name="android:colorBackground">@color/light_background</item>
<item name="colorSurface">@color/white</item>
<item name="colorOnBackground">@color/black</item>
<item name="colorOnSurface">@color/black</item>

<!-- Status bar color -->
<item name="android:statusBarColor" tools:targetApi="l">?attr/colorPrimaryVariant</item>

<!-- Typography and Shape Customization -->
<item name="textAppearanceHeadlineSmall">@style/TextAppearance.Material3.HeadlineSmall</item>
<item name="shapeAppearanceSmallComponent">@style/ShapeAppearance.App.SmallComponent</item>
</style>

<!-- Theme for the Splash Screen -->
<style name="Theme.App.SplashScreen" parent="Theme.Material3.DayNight.NoActionBar">
<item name="android:windowBackground">@drawable/splash_background</item>
<item name="android:statusBarColor">@color/blue_primary</item>
</style>

<!-- Custom shape for rounded corners everywhere -->
<style name="ShapeAppearance.App.SmallComponent" parent="ShapeAppearance.Material3.SmallComponent">
<item name="cornerFamily">rounded</item>
<item name="cornerSize">8dp</item>
</style>

<!-- Custom Color Palette (Define these in res/values/colors.xml) -->
<!--
<color name="blue_primary">#2196F3</color>
<color name="blue_dark">#1976D2</color>
<color name="orange_accent">#FF9800</color>
<color name="orange_dark">#F57C00</color>
<color name="white">#FFFFFF</color>
<color name="black">#000000</color>
<color name="light_background">#F0F4F8</color>
-->

<!-- NOTE: For Dark Mode support, create a duplicate file at
res/values-night/themes.xml and change the color references:
<item name="android:colorBackground">@color/dark_background</item>
<item name="colorSurface">@color/dark_surface</item>
<item name="colorOnBackground">@color/white</item>
<item name="colorOnSurface">@color/white</item>
-->
</resources>
