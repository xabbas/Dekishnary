# Android UI/UX Development Guidelines
> Adapted from the GNOME Human Interface Guidelines (HIG) for Android development.  
> Use this document as a reference when designing and building Android apps — pass it to AI assistants as context for consistent, high-quality UI decisions.

---

## Table of Contents

1. [Design Principles](#1-design-principles)
2. [App Naming](#2-app-naming)
3. [Writing Style](#3-writing-style)
4. [Typography](#4-typography)
5. [UI Icons](#5-ui-icons)
6. [Visual Styling — Light, Dark & High Contrast](#6-visual-styling--light-dark--high-contrast)
7. [Navigation](#7-navigation)
8. [Scaling & Adaptiveness](#8-scaling--adaptiveness)
9. [Accessibility](#9-accessibility)
10. [Touch & Pointer Interaction](#10-touch--pointer-interaction)
11. [Keyboard Support](#11-keyboard-support)
12. [Windows & Screens](#12-windows--screens)
13. [Header / Top App Bars](#13-header--top-app-bars)
14. [Popovers & Bottom Sheets](#14-popovers--bottom-sheets)
15. [Utility Panes & Side Panels](#15-utility-panes--side-panels)
16. [Lists & Boxed Lists](#16-lists--boxed-lists)
17. [Grid Views](#17-grid-views)
18. [Selection & Edit Modes](#18-selection--edit-modes)
19. [Navigation Patterns — Browsing](#19-navigation-patterns--browsing)
20. [Navigation Patterns — View Switchers & Bottom Navigation](#20-navigation-patterns--view-switchers--bottom-navigation)
21. [Navigation Patterns — Tabs](#21-navigation-patterns--tabs)
22. [Navigation Patterns — Sidebars & Navigation Drawers](#22-navigation-patterns--sidebars--navigation-drawers)
23. [Navigation Patterns — Search](#23-navigation-patterns--search)
24. [Controls — Buttons](#24-controls--buttons)
25. [Controls — Menus & Context Menus](#25-controls--menus--context-menus)
26. [Controls — Switches](#26-controls--switches)
27. [Controls — Text Fields](#27-controls--text-fields)
28. [Controls — Checkboxes](#28-controls--checkboxes)
29. [Controls — Radio Buttons](#29-controls--radio-buttons)
30. [Controls — Drop-Down Lists (Spinners / Exposed Dropdowns)](#30-controls--drop-down-lists-spinners--exposed-dropdowns)
31. [Controls — Sliders](#31-controls--sliders)
32. [Controls — Number Inputs (Spin Buttons)](#32-controls--number-inputs-spin-buttons)
33. [Feedback — Notifications](#33-feedback--notifications)
34. [Feedback — Toasts & Snackbars](#34-feedback--toasts--snackbars)
35. [Feedback — Banners & Info Bars](#35-feedback--banners--info-bars)
36. [Feedback — Progress Bars](#36-feedback--progress-bars)
37. [Feedback — Spinners / Loading Indicators](#37-feedback--spinners--loading-indicators)
38. [Feedback — Dialogs](#38-feedback--dialogs)
39. [Feedback — Placeholder / Empty State Pages](#39-feedback--placeholder--empty-state-pages)
40. [Feedback — Tooltips](#40-feedback--tooltips)

---

## 1. Design Principles

These three principles underpin every decision in this guide. Apply them first before reaching for a specific pattern.

### 1.1 Design for People

- Prioritize inclusivity: accommodate different physical abilities, cultures, screen sizes, and input methods.
- Require as little specialist knowledge as possible to use the app.
- Every design decision should reduce friction for a real person in a real situation.

### 1.2 Make It Simple

- The best apps do one thing and do it well. Resist the urge to build for every possible user in every possible situation.
- Apply the principle of simplicity to each individual screen, not just the app as a whole.
- Do not overwhelm users with too many elements at once. Use progressive disclosure and clear navigation to guide them.
- Frequently used actions must be immediately accessible. Less important actions can be buried in menus or secondary screens.
- Each screen should have a single, clear focus or purpose.

### 1.3 Reduce User Effort

- If something can be done automatically, do it automatically.
- Minimize the number of steps required to complete any task.
- Reduce the amount of information users need to hold in memory (use recent lists, autocomplete, smart defaults).
- Keep all text short and to the point.

### 1.4 Be Considerate

- Anticipate and prevent mistakes before they happen.
- Prefer **undo** over confirmation dialogs for destructive actions. Undo is less disruptive and gives users more time to change their minds.
- Respect the user's attention: do not interrupt or distract unnecessarily.
- Never pop up dialogs, overlays, or notifications that the user did not trigger.

---

## 2. App Naming

### 2.1 What Makes a Good Name

A good app name:
- Consists of **one or two simple nouns**.
- Is related to the app's domain (e.g., *Folio* for a document reader, *Celluloid* for video).
- Is **short** — fewer than 15 characters.
- Is easy to pronounce aloud.
- Pairs well with an icon, ideally by referencing a physical object or recognizable concept.
- Uses **title case** (e.g., *Icon Preview*, not *icon preview* or *ICON PREVIEW*).

### 2.2 What to Avoid

- Using trademarks or the names of other projects.
- A platform-prefix pattern (e.g., *AndroidNotes*).
- Overly long names, acronyms, or abbreviations.
- Puns or inside jokes that won't translate.
- Non-standard punctuation or invented compound words (e.g., *Sup3rWriter*).
- Made-up words that have no connection to the app's purpose.

### 2.3 How to Choose a Name

1. **Brainstorm** — Write down all words from your app's domain. Use a thesaurus to expand the list.
2. **Shortlist** — Identify the five strongest candidates from the list.
3. **Check availability** — Search the Play Store, the web, and package registries. Discard names already in use.
4. **Pick a winner** — Favor uniqueness, pleasant sound when spoken, and alignment with the app's character.

---

## 3. Writing Style

### 3.1 General Style

- UI text must be **short and to the point**. This speeds comprehension and reduces the cost of translation.
- Find the fewest words that convey the full meaning. A three-word label that is clear beats a one-word label that is ambiguous.
- Maintain a **neutral tone**. Avoid "you" or "my" where possible. When referring to something belonging to the user, prefer "your" over "my" (e.g., *Your Records*, not *My Records*).

### 3.2 Terminology

- Use words familiar to the people who will use your app — especially domain-specific terms when they apply (e.g., *Chart* instead of *Patient Record* in a medical app).
- Use one consistent term per concept throughout the entire app. Never alternate between synonyms (e.g., don't use both *Remove* and *Delete* to mean the same thing).
- When referring to UI elements, use the standard platform terms.

### 3.3 Translations

- Write original text in standard English that translates cleanly.
- Never construct a sentence that spans multiple controls — it will break in translation.
- Avoid Latin abbreviations (*i.e.*, *e.g.*): write out *for example* or *that is*.
- Do not assume left-to-right layout in strings (e.g., avoid "button on the left").

### 3.4 Capitalization

Two styles apply throughout:

#### Header Capitalization
Used for: headings, tab titles, view titles, button labels, switch labels, menu items, tooltips.

Capitalize the first letter of:
- All words with **four or more letters**.
- All **verbs** regardless of length (*Be*, *Are*, *Is*, *See*, *Add*).
- All **nouns** regardless of length.
- The **first and last word** of any phrase.
- Each part of a hyphenated word (e.g., *Self-Test*, *Post-Install*).

Examples:
- ✅ *Create a Document*
- ✅ *Find and Replace*
- ✅ *Document Cannot Be Found*

#### Sentence Capitalization
Used for: checkbox labels, radio button labels, slider labels, text field labels, combo box labels, explanatory text in dialogs, notification body text.

Capitalize only the first word and proper nouns.

Examples:
- ✅ *The document cannot be found in this location*
- ✅ *Finding results for London*

### 3.5 Heading Style

Headings are concise and omit auxiliary verbs (*have*, *is*) and articles (*a*, *an*, *the*) unless using the informal sentence style.

- Standard: *Three Documents Updated* (not *Three Documents Have Been Updated*)
- Informal sentence style (for a warmer tone): Write as a full sentence, use sentence capitalization, retain bold weight. Example: *File has changed on disk*

### 3.6 Ellipses (…)

Use an ellipsis at the end of a label when **further input or confirmation is required** before the action is carried out:
- ✅ *Save As…*
- ✅ *Delete…*
- ✅ *Share…*

Do **not** use an ellipsis on labels like *Preferences* or *Settings* — these open windows but don't perform an action requiring further input.

### 3.7 Periods

UI text generally does **not** end with a period. This applies to headings, descriptions, and single sentences.

Use periods only when you need to break up a paragraph into multiple sentences, or when text forms part of a longer multi-paragraph body.

---

## 4. Typography

### 4.1 General Guidelines

- Use the **default system font** (Roboto on Android) wherever possible. Do not ship a custom font just for branding unless it's essential.
- Never place text directly over a complex graphical background or texture — this reduces contrast and harms readability, especially for users with visual impairments.

### 4.2 Variants, Sizes & Weights

- Use different weights and colors to distinguish information hierarchy — but keep the number of distinct variants to a minimum. Too many sizes and weights create visual noise.
- Use **smaller and/or lighter** text for less important information.
- Use **heavier/darker** text to draw attention to important information.
- Avoid *italic* or oblique faces — they are visually complex and can be distracting.
- Do **not** use ALL CAPS for body text.
- Do **not** hard-code font sizes — use the system's scalable text size settings so accessibility features (large text mode) work correctly.

### 4.3 Standard Text Styles (Android / Material You Equivalents)

| Role | Material 3 Style | Usage |
|---|---|---|
| Body | `bodyMedium` / `bodyLarge` | Default text for labels and descriptive UI text |
| Heading | `titleMedium` / `titleLarge` | UI headings, section headers, group titles |
| Caption | `labelSmall` / `bodySmall` | Sub-text, secondary metadata |
| Display / Hero | `displaySmall` — `displayLarge` | Welcome screens, onboarding, greeter pages only |
| Title 1–4 | `headlineMedium` — `headlineLarge` | Placeholder graphics, section breaks |

Always express font sizes as **SP (scale-independent pixels)** so they scale with the user's text size preference.

### 4.4 Use Correct Unicode Characters

| Usage | Wrong | Right | Character |
|---|---|---|---|
| Quotation | `"quote"` | "quote" | U+201C / U+201D |
| Multiplication | `1024x768` | 1024×768 | U+00D7 |
| Ellipsis | `...` | … | U+2026 |
| Apostrophe | `user's` | user's | U+2019 |
| Bullet | `* item` | • item | U+2022 |
| Ranges | `June-July` | June–July | U+2013 |
| Units | `32GB` | 32 GB | U+202F (narrow no-break space) |

---

## 5. UI Icons

### 5.1 Icon Style

- Use **symbolic / outlined** icons for UI controls — simple, monochrome icons that work at small sizes.
- Material Symbols (outlined weight) is the recommended icon set for Android.
- Full-color icons are reserved for app icons and large illustrative contexts (e.g., file type icons in a file manager).
- Programmatically tint icons to match the current theme — do not bake a specific color into the drawable.

### 5.2 Finding Icons

- Use the **Material Symbols** library as the primary source. These are designed to be consistent in weight and optical size.
- Reuse existing icons rather than creating custom ones wherever possible.

### 5.3 When to Use Icons

- Controls should have **either** a label or an icon — not both — unless the design specifically benefits from the combination (e.g., bottom navigation tabs, navigation drawer items).
- Only use an icon without a label if the icon will be **immediately recognized** by your users. The set of truly universal icons is small: search, back/forward, share, add, close, more (overflow), menu.
- Domain-specific icons can be used without labels when users of that domain will recognize them.
- Some icons only work **as part of a set** (e.g., media controls: play, pause, stop, skip). Do not use one in isolation.
- When in doubt, use a text label.

### 5.4 Creating Custom Icons

When you need an icon that doesn't exist in the standard set:
- Draw at **24×24dp**, with a 2dp consistent stroke weight.
- Use a simple, orthogonal (non-perspective) view.
- Define in monochrome; tint programmatically.
- Identify a **single property** to communicate per icon — don't repeat context that's already established by surrounding icons.
- Align all shapes to the pixel grid.
- Test the icon with colors inverted (dark theme / high-contrast).

---

## 6. Visual Styling — Light, Dark & High Contrast

### 6.1 Light and Dark Themes

- Most apps should default to the **light theme**. Apps that display rich visual content (video, photo editing, maps) may default to dark.
- Apps should **follow the system-wide dark mode setting** (`AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM`). This respects the user's OS preference.
- Apps may offer a per-app theme preference, with three options: *Light*, *Dark*, and *Follow system*. Per-app preferences are most valuable in long-use apps like text editors.
- When providing a per-app preference, do not offer fewer than these three options.

### 6.2 High Contrast Mode

- Test your app with the system **High Contrast** accessibility setting enabled. Every part of the UI must render correctly.
- Do not use color as the **only** means to distinguish information. Always pair color with shape, position, or a text label.
- Avoid flashing or blinking UI elements — they can trigger seizures.

### 6.3 Custom Styling

- Keep custom styling to a minimum. Use Material You / system color tokens wherever possible — they automatically adapt to light, dark, and high-contrast modes.
- When customizing individual components, use the design system's color roles (`primary`, `onPrimary`, `surface`, `error`, etc.) rather than hard-coded hex values.
- Run the full accessibility test suite on any screen that uses custom-styled components.

---

## 7. Navigation

### 7.1 General Structure

- Each screen should have a **single, clear focus**. Do not pack too much into one view.
- Avoid deeply nested navigation hierarchies. As a rule, navigation depth should not exceed **two levels** from the top.
- Do not combine multiple navigation patterns in non-standard ways — keep navigation simple and consistent.

### 7.2 Flat Navigation

The simplest pattern: a small number of equivalent top-level destinations, all accessible from anywhere in the app.

- Use a **Bottom Navigation Bar** (2–5 destinations) for flat navigation structures.
- Use a **Navigation Drawer** when you have more destinations than fit in a bottom bar, or when destinations are dynamic (e.g., a messaging app's conversation list).
- Each destination in a bottom bar or drawer should be a noun, not a verb (e.g., *Albums*, not *Browse Albums*).
- Use **header capitalization** for destination labels.

### 7.3 Hierarchical Navigation

A parent view links to multiple child views. The user drills down and comes back with the Back button.

- Use hierarchical navigation for collections: a list or grid of items, each of which has a detail view.
- The Back button (top-left of the app bar, or the system back gesture) must always return the user to the parent view.
- The app bar heading should update to reflect the current view.

### 7.4 Combining Patterns

For complex apps, combine flat top-level navigation (bottom bar / drawer) with hierarchical navigation below each top-level destination. This is the most common structure for content-rich apps.

---

## 8. Scaling & Adaptiveness

### 8.1 Adaptive Design Principles

- Design mobile-first: start from the smallest screen (360dp wide) and work up to large tablets and foldables.
- Support the full range: **360dp wide (phone)** up to **1280dp+ (large tablet / desktop)**.
- Use adaptive layouts (`WindowSizeClass` in Jetpack Compose / `SlidingPaneLayout` in Views) to switch between layouts at breakpoints.
- Avoid layouts with many fixed side-by-side panes — they cannot adapt to narrow screens.

### 8.2 Breakpoints

| Class | Width | Typical Device |
|---|---|---|
| Compact | < 600dp | Phone (portrait) |
| Medium | 600dp–840dp | Foldable unfolded, tablet portrait |
| Expanded | > 840dp | Tablet landscape, desktop |

- In **Compact**: single-pane navigation, bottom bar.
- In **Medium**: consider a navigation rail instead of a bottom bar; consider a two-pane layout for list-detail.
- In **Expanded**: use a navigation drawer; show a persistent list-detail two-pane layout.

### 8.3 Content Width Limits

Large screens require maximum-width containers to prevent content from becoming uncomfortably wide:
- Body text should not exceed **~660dp** in width.
- Cards and list content should be contained within a **centered max-width column** (typically 840dp–1200dp) rather than spanning the full screen.
- Sidebars should never look excessively wide or narrow — their width should scale proportionally.

### 8.4 Smooth Resizing

- Resizing or rotation should be smooth and free of layout jumps. Use animated transitions when switching between breakpoint layouts.
- Do not make assumptions about input method based on screen size. Large screens can have touch; small phones can be paired with keyboards.

---

## 9. Accessibility

### 9.1 Core Principle

Good design and accessibility are mutually reinforcing. Following these guidelines closely is the single best thing you can do for accessibility.

### 9.2 Content Descriptions (Accessible Names)

- **Every interactive element** that lacks a visible text label must have a `contentDescription` (Views) or `semantics { contentDescription = "…" }` (Compose).
- Descriptions should be **short and descriptive** — say what the control does, not what it looks like.
- Override default descriptions where the system-generated text is not meaningful in context.
- For decorative images, set `contentDescription = null` / `isDecorative = true` to tell screen readers to skip them.

### 9.3 Testing Checklist

Test your entire app against each of these:

| Test | What to Check |
|---|---|
| **High Contrast mode** | All UI renders correctly; no information conveyed only by color |
| **Large Text (Display Size + Font Size)** | All labels remain legible; no text is clipped or overlapping |
| **TalkBack (screen reader)** | Every element is announced; accessible names are accurate; app is fully usable without sight |
| **Switch Access / Keyboard navigation** | Every interactive element is reachable; focus order is logical |
| **On-screen keyboard** | Every text entry is usable with the OSK; no inputs are hidden behind the keyboard |

### 9.4 Minimum Touch Target Sizes

- Interactive elements must be at least **48×48dp** in touch target size (Material Design requirement, WCAG 2.5.5).
- If a visual element is smaller (e.g., a 24dp icon), pad it with invisible hit area to meet the 48dp minimum.

### 9.5 Color and Contrast

- Text must meet WCAG AA contrast ratios: **4.5:1** for normal text, **3:1** for large text (18sp+ or 14sp+ bold).
- Never rely solely on color to communicate state (e.g., error state, selection). Always pair with an icon, label, or shape change.

---

## 10. Touch & Pointer Interaction

### 10.1 General Guidelines

- Design for a range of physical abilities and pointing precision. Assume some users will have low pointer accuracy.
- Touch targets must be large enough for comfortable use: minimum **48×48dp**.
- Do not rely on **hover** to reveal actions or critical information — hover does not exist on most touch devices.
- Do not assign actions to **double-tap** or **long-press** as the only way to reach them. These gestures are not discoverable. When you do use long-press, ensure the same action is also accessible through a visible control (e.g., a context menu icon).
- Do not reference specific input devices in UI text. Write "tap" or "select", not "click" or "tap here with your finger".

### 10.2 Primary & Secondary Actions

- **Primary (tap/click):** activates, opens, or selects.
- **Secondary (long-press → context menu):** reveals additional actions for a specific item.
  - Secondary actions should not be the **only** way to reach an action.
  - Context menus should only appear when there is a meaningful set of relevant items to show.

### 10.3 Scrolling, Panning & Zooming

| Operation | Behavior |
|---|---|
| Scroll (vertical list) | Single-finger drag |
| Pan (map, canvas) | Single-finger drag |
| Zoom (content view) | Pinch gesture |
| Zoom (alternative) | Double-tap to zoom in; double-tap again to zoom out |

- Press **Back** (or swipe back) while a drag/draw operation is in progress should cancel it.
- System-reserved gestures (swipe from bottom edge, swipe from top for notifications) must not be overridden by app gestures.

---

## 11. Keyboard Support

Keyboard support is essential for accessibility (users with mobility impairments) and also improves the experience for users with physical keyboards (tablets, foldables, Chromebooks).

### 11.1 Core Rule

Every action in the app that can be done by touch must also be reachable via **keyboard alone**.

### 11.2 Shortcut Keys

- Implement the standard platform keyboard shortcuts where applicable (see table below).
- Assign shortcuts to your most frequently used actions. Do not assign shortcuts to everything.
- Use **Ctrl + Letter** as the primary pattern.
- Use **Shift + Ctrl + Letter** for the reverse or extension of a Ctrl shortcut (e.g., Ctrl+Z = undo, Shift+Ctrl+Z = redo).
- Make shortcuts mnemonic where possible (Ctrl+E for Edit).
- Do not use **Alt** for shortcuts — it conflicts with system access keys.
- Do not use shortcuts that require awkward one-handed reaches.

### 11.3 Standard Keyboard Shortcuts

| Keys | Action |
|---|---|
| `Ctrl+N` | New item |
| `Ctrl+O` | Open |
| `Ctrl+S` | Save |
| `Ctrl+Z` | Undo |
| `Shift+Ctrl+Z` | Redo |
| `Ctrl+X` | Cut |
| `Ctrl+C` | Copy |
| `Ctrl+V` | Paste |
| `Ctrl+A` | Select all |
| `Ctrl+F` | Find / Search |
| `Ctrl+W` | Close current tab or screen |
| `Tab` | Move focus to next control |
| `Shift+Tab` | Move focus to previous control |
| `Enter` / `Space` | Activate focused control |
| `Esc` | Close current dialog, popover, or menu |
| `F10` | Open primary menu |

### 11.4 Focus Navigation

- Every interactive element must be reachable by Tab / Shift+Tab.
- Focus order must follow a **logical reading order** (top-to-bottom, left-to-right in LTR locales).
- Control labels must immediately precede their control in the focus order.
- Where possible, Arrow Keys should allow directional navigation within a list, grid, or toolbar.
- Play an alert sound when Tab cannot move focus (e.g., focus is trapped at a boundary).

---

## 12. Windows & Screens

### 12.1 Primary Screens (Activities / Fragments)

- Primary screens host the main functionality and are shown when the app launches.
- Each primary screen should be **independent** — closing one should not close others.
- Apps may support single-screen or multi-window (split-screen on Android) operation.
- All primary screens must be resizable and handle configuration changes (rotation, window resize) gracefully.
- Default screen layout should suit the content: content-heavy apps (video, documents) should use the available space efficiently; settings screens with limited UI should not leave large blank areas.

### 12.2 Secondary Screens (Secondary Activities / Dialogs)

- Secondary screens contain supplemental controls or information (settings, detail views, about screens).
- A secondary screen should always be associated with a parent — finishing the parent should also finish any secondary screens it opened.
- Secondary screens are typically **modal** to their parent. Non-modal secondary screens are acceptable only when they provide equivalent functionality (e.g., a floating palette).
- Do not stack secondary screens on top of each other more than one level deep.
- Secondary screens should not be larger in content than their parent screens; keep them simple and focused.

### 12.3 General Guidelines

- Support `Ctrl+W` to close the current screen on devices with keyboards. Modal dialogs must also close on `Esc`.
- Restore previous window size and scroll position when the app restarts.

---

## 13. Header / Top App Bars

The top app bar is the primary container for navigation controls and key actions.

### 13.1 Structure

- **Start (left in LTR):** Navigation icon (back arrow, hamburger menu, or close ×).
- **Center:** Screen title, or a search bar when search is active.
- **End (right in LTR):** Primary action icons (1–3 max), overflow menu (⋮).

### 13.2 Guidelines

- Keep the top app bar **uncluttered** — maximum 3 icon buttons before requiring an overflow menu.
- The app bar content **must update** as the user navigates between views (title, icons, and menu items should reflect the current screen).
- Always leave enough space in the app bar for drag-to-move on desktop/freeform windowing.
- All icon buttons in the top app bar must have **tooltips** (content descriptions visible on long-press).
- Use icon-only buttons in the app bar where the icon is universally recognizable. Otherwise, use a text button or a text + icon button.
- Avoid placing buttons in the app bar that have both a text label only and are styled as full-color action buttons — this creates visual inconsistency. Add an icon, or move the action to the screen body.

### 13.3 Button Style in the App Bar

- App bar icon buttons should appear without a visible background by default (transparent / ghost style).
- Reserve the **filled / tonal** button styles for action buttons in the screen body, not the app bar.
- Group related buttons visually with spacing or a divider (e.g., back and forward in a browser).

### 13.4 Collapsing / Medium / Large App Bar

Use a medium or large app bar (which collapses on scroll) when:
- The screen title is long and benefits from prominent display at rest.
- The screen content is a list or feed that the user will scroll through.

Use a small (standard) app bar for:
- Detail views
- Dialogs and secondary screens
- Any screen where the title is short

---

## 14. Popovers & Bottom Sheets

### 14.1 Popovers (Dropdown / Anchored Overlays)

A popover is a floating panel anchored to a specific control, used to present a contained set of controls or options.

**Guidelines:**
- Keep popovers **small and simple** — they should not cover more than a third of the screen.
- Do not mix too many different types of control within the same popover. Group controls of the same type.
- If the purpose of the popover's content is not obvious from context, give it a heading.
- Do not add a *Close* or *Done* button — tapping outside or pressing `Esc` should dismiss it.
- `Esc` must always dismiss an open popover.

### 14.2 Bottom Sheets

Bottom sheets are the primary Android equivalent of popovers for touch-first interfaces.

- **Modal bottom sheet:** used for a focused task or selection. Dismissed by tapping the scrim or swiping down.
- **Persistent bottom sheet:** used for supplementary content that coexists with the main view.
- Keep bottom sheets focused on a single task. Avoid putting unrelated controls in the same sheet.
- Provide a drag handle at the top for user discoverability.
- Bottom sheets that contain forms should handle the soft keyboard gracefully (resize or scroll).

---

## 15. Utility Panes & Side Panels

A utility pane is a vertical panel alongside the main content area that shows properties, tools, or detail information.

### 15.1 When to Use

- Use a utility pane when users need to simultaneously view and interact with the main content and a set of related controls.
- Do not use a utility pane for navigation between top-level destinations — use a navigation drawer for that.

### 15.2 Guidelines

- On **Compact** screens, replace the utility pane with a **modal bottom sheet** or a secondary screen.
- On **Medium** and **Expanded** screens, the pane can be shown alongside the content.
- Ensure the pane width proportionally scales with the window — it should never look excessively wide or narrow.
- Provide a way to collapse or dismiss the pane when it is not needed.

---

## 16. Lists & Boxed Lists

### 16.1 When to Use

- Use a **boxed list** (a contained list with rounded borders, like `CardView` or Compose's `Card`) for small, static sets of items — typically settings, options, or a short collection.
- For large or dynamic lists (long feeds, search results, collections), use a plain `RecyclerView` / `LazyColumn`.

### 16.2 Guidelines

- Organize list items semantically — group related items into sections with headings.
- Each section heading should use **header capitalization**.
- Rows can contain purely informational content, controls, or act as navigation links (rows that navigate forward should show a right-pointing chevron at the end).
- Rows that contain a control (switch, checkbox, etc.) should have only **one or two controls max**. Tapping the row background should trigger the primary control.
- If a row contains multiple text elements, differentiate them with text size, weight, or color (e.g., title + subtitle).
- Icons in list rows should use the **symbolic / outlined style**. Full-color icons visually dominate a list.
- Lists must have a **minimum and maximum width** to support adaptive layouts. Center them within a max-width container on large screens.

### 16.3 Predefined Row Types (Android Equivalents)

| Row Type | Description | Android Pattern |
|---|---|---|
| **Switch row** | Title + subtitle + toggle | `SwitchPreference` / Custom `ListItem` |
| **Action row** | Title + subtitle + chevron | `ListItem` with trailing icon |
| **Drop-down row** | Title + inline spinner/dropdown | `ExposedDropdownMenu` in a row |
| **Entry row** | Inline text field | `TextInputLayout` in a list row |
| **Spinner row** | Numeric input with +/- | Custom row with `NumberPicker` |
| **Property row** | Label + read-only value | Simple two-column text row |
| **Expander row** | Expandable section with sub-rows | `ExpandableListView` or Compose `AnimatedVisibility` |

### 16.4 Editable Lists

For lists where users add, remove, and reorder items:
- Provide an **add button** at the top or bottom of the list (a floating action button at the bottom-right is the standard Android pattern).
- Each row should have a **remove (delete) button** at the end.
- For reordering, include **drag handles** at the start of each row (`ItemTouchHelper` in RecyclerView).
- When drag handles are shown, replace the separate delete button with a row overflow menu containing *Move Up*, *Move Down*, and *Remove* (required for accessibility).

---

## 17. Grid Views

### 17.1 When to Use

Grid views display content items in a two-dimensional layout. They are most appropriate for visual content where items are uniform in size and type (photos, album art, app icons).

### 17.2 Guidelines

- Choose a grid column count that keeps items at a comfortable size across screen widths. Use an **adaptive column count** that changes at breakpoints.
- Minimum item tap target remains **48×48dp** regardless of grid density.
- Provide meaningful content descriptions for each grid item for screen reader users.
- When a grid is empty, show a placeholder / empty state (see [Section 39](#39-feedback--placeholder--empty-state-pages)).

---

## 18. Selection & Edit Modes

### 18.1 Selection Mode

Use selection mode when users need to act on multiple items at once (e.g., delete multiple emails, add multiple photos to an album).

**Triggering selection mode:**
- Long-press an item to enter selection mode and select that item.
- Tapping the checkbox/selection indicator on hover also enters selection mode.
- A secondary tap on any item while in selection mode toggles its selection.

**While selection mode is active:**
- The top app bar heading shows the count of selected items.
- A *Cancel* or *Close* button is shown in the app bar to exit selection mode.
- An **action bar at the bottom of the screen** shows available bulk actions (delete, share, move, etc.).
- Tapping anywhere on a content item (not just the checkbox) should toggle its selection.

**Usage rules:**
- Only use selection mode if there are **at least three distinct actions** that can be taken on selected items.
- If fewer actions exist, consider showing a single permanently-visible action, or use edit mode instead.

### 18.2 Edit Mode

Edit mode provides a distinct state for editing a content collection (e.g., editing a playlist or reordering a home screen).

- Use edit mode when **editing is distinct from the primary interaction** (e.g., the primary interaction is playback; editing is a separate activity).
- Do not use edit mode if editing is the primary way users interact with the collection — in that case, show editing controls by default.
- Edit mode is triggered by a dedicated **Edit** button. A corresponding **Done** button exits edit mode.
- Limit edit mode actions per item to **two or three**. All actions must fit comfortably alongside or overlaid on content items.

---

## 19. Navigation Patterns — Browsing

Browsing is hierarchical navigation: the user opens an item from a list or grid, views a detail screen, and returns with Back.

### 19.1 Guidelines

- The **back button / back gesture** must always return the user to the previous screen.
- In LTR locales, the back button is **top-left** in the app bar. This is a strong convention — do not move it.
- The app bar heading must update to reflect the current view.
- Support the system **Back** gesture (swipe from left edge on Android 10+) correctly using `OnBackPressedDispatcher` or Compose's `BackHandler`.
- Avoid hierarchies deeper than **two levels** (list → detail is one level; list → category → detail is two levels, which is the maximum recommended).

---

## 20. Navigation Patterns — View Switchers & Bottom Navigation

A view switcher allows switching between a small, fixed set of top-level destinations.

### 20.1 When to Use

- Use a **Bottom Navigation Bar** for **2–5 top-level destinations** that users switch between frequently.
- Use a **Navigation Rail** (vertical bar on the left side) on medium-width screens (tablets in portrait, foldables).
- Use a **Navigation Drawer** for **5+ destinations** or when destination labels are too long for a bottom bar.

### 20.2 Guidelines

- Label each destination with a **noun**, not a verb: *Albums*, not *Browse Albums*.
- Use **header capitalization** for labels.
- Each destination label should be a similar length to the others.
- Bottom nav destinations can show a **badge** to indicate new content or activity in that tab.
- The view switcher must be hidden or replaced with a contextual back button when the user is in a sub-screen — the bottom bar stays only when the user is at the top level of a destination.
- On **Compact** screens: Bottom Navigation Bar.
- On **Medium** screens: Navigation Rail.
- On **Expanded** screens: Navigation Drawer (persistent, always open).

---

## 21. Navigation Patterns — Tabs

Tabs allow a window to contain a set of content items (pages, documents, browser tabs).

### 21.1 When to Use

Tabs are for **editor and browser-type apps** where the user maintains multiple open items simultaneously (not for top-level app navigation — use bottom nav for that).

### 21.2 Guidelines

- Tab labels should be **short and concise** — the most useful part of the label must remain visible when the tab is narrow.
- Show or hide the tab bar based on context: always visible if tabs are integral; hidden when there is only one tab open.
- Each tab should have a **context menu** (long-press) with options: *Move to New Window* (if supported) and *Close* (always last).
- Avoid directional references (*left*, *right*) in tab menus — these break in RTL locales.

### 21.3 Keyboard Shortcuts for Tabs

| Shortcut | Action |
|---|---|
| `Ctrl+T` | New tab |
| `Ctrl+W` | Close current tab |
| `Ctrl+Page Up` | Next tab |
| `Ctrl+Page Down` | Previous tab |
| `Ctrl+Tab` | Cycle tabs |
| `Alt+1`–`9` | Switch to tab 1–9 |

---

## 22. Navigation Patterns — Sidebars & Navigation Drawers

### 22.1 When to Use

- Use a navigation drawer when you have more destinations than fit in a bottom bar, or when destinations are **dynamic** (e.g., a conversation list in a messaging app, or a folder list in a file manager).
- Sidebars are also suited to contexts where users frequently switch between locations.
- Do not use a sidebar/drawer for apps with rich immersive content (video players, games) — it distracts from the content.

### 22.2 Guidelines

- Order items according to what is most useful. For dynamic items, sort by **most recently updated** at the top.
- Controls that filter or affect the sidebar list (e.g., a search bar) should be placed **above** the list.
- Each list row can contain multiple lines (title + subtitle) and an icon or avatar — but do not let secondary text overshadow the primary label.
- On **Expanded** screens, the navigation drawer should be **persistent** (always visible). On **Compact** and **Medium** screens, it should be a **modal drawer** (opens on hamburger tap, closes on scrim tap).

---

## 23. Navigation Patterns — Search

### 23.1 When to Use

Provide search whenever:
- There are more items than can be conveniently browsed.
- The items have a textual component.

Examples: document collection, contacts, settings, country picker.

### 23.2 Activating Search

Standard Android search activation:
- Tap the **search icon** in the app bar (this icon should toggle — tapping it again closes the search bar).
- Press **Ctrl+F** when a hardware keyboard is connected.
- **Type to search**: begin typing anywhere on a list screen to activate search automatically.

If search is especially central to the app, embed the search bar permanently (e.g., a shopping app where search is the primary interaction).

### 23.3 Search Results

- Search must be **live** — results update as the user types. Do not require pressing a Search button to trigger results.
- Results must be **fast**. Use debouncing to avoid excessive queries, but results should feel immediate.
- When a search term returns no results, show a clear empty state: a simple *No results for "term"* message is sufficient.
- Show results **incrementally** as they are found — do not wait for all results before displaying the first ones.
- Order results by **relevance**, not alphabetically.

### 23.4 Additional Search Guidelines

- Search should be **global** — return results from all parts of the app, not just the current view.
- Be **tolerant of typos**: use fuzzy/approximate matching.
- Support **broad matching**: a city search could match the country it is in.

---

## 24. Controls — Buttons

### 24.1 General Guidelines

- Outside of the app bar, buttons should contain **either** an icon or a label — not both, unless the layout specifically benefits (e.g., a prominent call-to-action).
- Do not use more than **one or two distinct button widths** in the same screen. Buttons placed next to each other should have the same width.
- Do not assign actions to **double-tap** or **secondary-tap** on a button. Users will not discover these.
- Make buttons that cannot be used right now **disabled / insensitive** — do not show an error only when the user taps them.
- Button labels use **header capitalization** and **imperative verbs**: *Save*, *Delete*, *Share*, *Update*.
- Keep button labels short. Consider how they will expand in translation.

### 24.2 Toggle Buttons

- Toggle buttons switch between two states (active / inactive).
- Use toggle buttons when space is limited and the option has a clear binary nature.
- **Linked toggle buttons** (a segmented control / chip group) can be used for selecting one option from a small set. Each option label should be short.
- For non-space-constrained layouts, consider radio buttons instead of linked toggle buttons.

### 24.3 Button Styles

| Style | When to Use |
|---|---|
| **Filled** (Primary) | The single most important action on a screen. Use only once per screen. |
| **Filled Tonal** (Secondary) | Important secondary action. Can coexist with one filled button. |
| **Outlined** | Medium-emphasis action; not the primary CTA. |
| **Text** | Low-emphasis action; often used in dialogs and inline contexts. |
| **FAB (Floating Action Button)** | The primary creation or key action on a screen. One per screen. |
| **Extended FAB** | Same as FAB but with an icon + label for added clarity. |
| **Destructive (use `error` color role)** | Actions that permanently delete or cannot be undone. |
| **Suggested (use `primary` color role)** | The recommended next step in a flow. |

- Use the **destructive style** to highlight the irreversible consequence of a button.
- Use the **suggested / primary style** to draw attention to the recommended next action in a flow.
- Each screen should have **at most one** button using either the suggested or destructive style.

### 24.4 Pill & Circular Buttons

- **Pill-shaped buttons** (fully rounded corners) work well for primary standalone actions in open space.
- **Circular icon buttons** (FAB-style) are useful for compact button groups.

---

## 25. Controls — Menus & Context Menus

### 25.1 General Menu Guidelines

- Label menu items with **verbs for commands** and **adjectives or nouns for settings**, using **header capitalization**.
- Menu items may include checkboxes or radio buttons.
- Two logical opposites can share a single menu item with a toggling label (e.g., *Play* ↔ *Pause*) — only do this when the toggle is obvious to users.
- Assign an **access key** to every menu item (relevant for hardware keyboard users).

### 25.2 Menu Size & Structure

- Menus should contain **3–12 items**; submenus should contain **3–6 items**.
- Order items by importance, task order, or expected frequency of use. Items at the top and bottom are most noticeable — reserve these positions for key actions.
- Group related items into sections separated by dividers. Keep actions, checkboxes, and radio buttons in separate sections — do not mix types.
- Do **not** nest submenus — they are hard to navigate and are especially problematic on touch devices.

### 25.3 Primary Menu (Overflow / "⋮")

- The primary (overflow) menu button uses a vertical three-dot icon.
- Place it at the **end (right) of the app bar**.
- Exception: If the screen uses hierarchical navigation, show the overflow menu only on the top-level view. Sub-views use a secondary menu if needed.
- Exception: If the screen has a navigation drawer, place the overflow above the drawer list.
- The button's tooltip / content description must read *"Main Menu"*.

**Standard primary menu items (always at the end of the menu):**
- *Settings* — opens the app's settings/preferences screen.
- *Keyboard Shortcuts* — opens a keyboard shortcuts reference (if the app supports shortcuts).
- *Help* — opens the app's help documentation.
- *About [App Name]* — opens the app's about screen. **Every app should have this.**

Do **not** include *Close* or *Exit* in the overflow menu — the user can close the app with the system back/home button.

### 25.4 Context Menus

- Triggered by **long-press** on a content item.
- Should provide a set of relevant actions for the specific item.
- Do not use context menus as the **only** way to access an action — the same action must also be accessible through visible UI.
- Context menu items follow the same capitalization and ordering rules as other menus.

---

## 26. Controls — Switches

### 26.1 When to Use

Switches control features, settings, or states that have a clear **on/off** nature.

- Prefer switches over checkboxes: they offer a larger touch target, fit modern UI layouts better, and are more action-oriented.
- Only use a switch if the binary on/off meaning can be clearly expressed by the label alone. If both states need separate labels, use radio buttons.

### 26.2 Guidelines

- Label switches with **nouns** using **header capitalization**: *Automatic Location*, *Dark Mode*, *Notifications*.
- The label should describe the feature being controlled, not the action of toggling it.
- Associate an access key with the label to allow keyboard focus.

### 26.3 Switch States

- The on/off state is communicated by thumb position and track color.
- Use an intermediate / indeterminate state (programmatic coloring) when a feature has been toggled on but has not yet taken effect (e.g., waiting for a network connection).
- If a feature is unavailable, **disable the switch** (`isEnabled = false`) rather than keeping it enabled but non-functional. This avoids confusing users into thinking the feature should respond.

---

## 27. Controls — Text Fields

### 27.1 When to Use

Use text fields for search, messaging, free-form input, and preferences that require text values. For list-based settings, an **entry row** (inline text field within a list row) is often cleaner.

### 27.2 Guidelines

- Text fields should have either a **floating label** or **placeholder text**.
  - Use a floating label when the purpose of the field must remain visible while content is entered.
  - Placeholder text alone is acceptable when the purpose is clear from context even while typing.
- Labels use **header capitalization**. Placeholders can be phrased as a noun label or as an instruction with an ellipsis: *Search for a city…*
- Size the text field to **visually suggest** the expected length of input (e.g., a postal code field should be short; a bio field should be taller).
- Apply changes when **Return is pressed** or the field **loses focus** (for settings/property fields).
- Embedded icons and buttons inside a text field (clear button, search icon, loading spinner) must use the **symbolic / outlined icon style**.

### 27.3 Text Validation

- Prefer showing **positive feedback** (green checkmark, success indicator) when the input is valid, over showing an error while the user is still typing.
- Show validation feedback in **real time** as the field is edited — do not wait until focus leaves the field.
- For critical formats (URLs, email addresses, hex colors), use inline error messages below the field.

### 27.4 Password Fields

- Use a dedicated password field (`PasswordTransformationMethod` / `TextField(visualTransformation = PasswordVisualTransformation())`).
- Provide a **show/hide toggle** (eye icon) so users can verify what they typed.
- Use this pattern for any sensitive input, not just passwords.

### 27.5 Autocomplete & Suggestions

- Show suggestions below the field as the user types. This reduces effort and errors.
- Use `AutoCompleteTextView` / `ExposedDropdownMenu` / Compose's dropdown patterns.

### 27.6 Tags / Chips

For fields that hold multiple discrete values (e.g., email recipients, tags):
- Display each value as a **chip** that can be individually removed.
- This aids readability and makes removal intuitive.

---

## 28. Controls — Checkboxes

### 28.1 When to Use

Checkboxes control binary (true/false) options. Prefer **switches** for standalone binary options. Use checkboxes when:
- Multiple options in a group can be independently selected (checkboxes are independent; radio buttons are mutually exclusive).
- The checkbox is part of a list row or a form where a switch would look out of place.
- The option naturally reads as a statement that is either true or false.

### 28.2 Guidelines

- Use **sentence capitalization** for checkbox labels: *Use custom font*, not *Use Custom Font*.
- Label checkboxes to clearly communicate the effect of **both** the checked and unchecked state.
- Avoid negative labels: *Play alert sound* is better than *Disable alert sound*.
- Clicking a checkbox should not change the value of other controls. It may change their enabled/visible state.
- If checking a checkbox enables other controls, place those controls immediately **below** the checkbox to visually indicate the dependency.

### 28.3 Mixed / Indeterminate State

When a checkbox represents a property shared by a selection of multiple items and the property is set for some but not all:
- Show the checkbox in an **indeterminate** state.
- **First tap:** check the box, applying the property to all selected items.
- **Second tap:** uncheck the box, removing the property from all selected items.
- **Third tap:** return to indeterminate, restoring each item's original value.

---

## 29. Controls — Radio Buttons

### 29.1 When to Use

Radio buttons allow **one selection from a set of mutually exclusive options**. Use them when:
- Each option needs its own label (unlike a switch, which describes both states in one label).
- The number of options is small (2–5). For longer sets, use a drop-down list.
- Showing all options simultaneously aids understanding and decision-making.

### 29.2 Guidelines

- One radio button in the group should always be selected, unless representing a mixed state across a multi-item selection.
- Use **sentence capitalization** for labels: *Single click to open*, not *Single Click to Open*.
- Group radio buttons under a clear section heading that describes what property they control.

---

## 30. Controls — Drop-Down Lists (Spinners / Exposed Dropdowns)

### 30.1 When to Use

Use drop-down lists (Android: `Spinner` / Material `ExposedDropdownMenuBox`) for:
- Selecting one option from a **medium-to-large** set (more than ~5 items).
- Settings or forms where showing all options simultaneously (radio buttons) would take too much space.

### 30.2 Guidelines

- Label the drop-down with **header capitalization**.
- The selected value should always be visible in the closed state.
- Use the **Exposed Dropdown Menu** pattern (Material Design) rather than the legacy `Spinner` for new code — it integrates with the text field style and is more accessible.
- For small sets (3–5 options), consider whether a **segmented button / radio button group** would be clearer.

---

## 31. Controls — Sliders

### 31.1 When to Use

Use a slider when:
- The range of values is **fixed and ordered** (has a known min and max).
- Adjusting relative to the current value is more important than selecting an exact absolute value.
- Real-time feedback as the value changes is desirable.
- The number of possible values is large.

For ranges without a fixed minimum or maximum, use a number input instead.

### 31.2 Guidelines

- Provide **real-time feedback** as the slider position changes (e.g., live audio preview for volume, live image update for brightness).
- Follow placement conventions: horizontal seek bars at the bottom of a video player, vertical sliders for mixing boards, etc. Familiar placement removes the need for a label.
- When unconventional, pair the slider with a **text label or icon** to identify it.
- Mark significant values with **tick marks or text** where helpful (e.g., left / center / right on an audio balance control).
- For cases where exact values are sometimes needed, link a **number input or text field** to the slider.

---

## 32. Controls — Number Inputs (Spin Buttons)

A number input is a text field with increment / decrement buttons, used for values in a range.

### 32.1 Guidelines

- Use when the user needs to **enter or fine-tune a specific numeric value**.
- Use when the range does not have a fixed maximum and/or minimum (where a slider would be inappropriate).
- Provide both manual typing and +/- button increment.
- Set a sensible increment step and min/max boundary.
- Pair with a slider for values that also benefit from relative/range interaction.

---

## 33. Feedback — Notifications

### 33.1 When to Use

Notifications inform users about events **outside the app context** — when the user is in another app or the screen is off.

Use notifications for:
- Completion of a long-running task (download, upload, sync).
- New incoming content (messages, emails).
- Time-sensitive information (calendar reminders, alerts).

If the message is only relevant **while the app is open**, use a **Snackbar/Toast** or **Banner** instead.

### 33.2 Guidelines

- **Do not spam.** Question whether the user genuinely needs to be interrupted by each event.
- For high-frequency events (new messages), show **periodic summaries** rather than one notification per event.
- Always provide a user-accessible option to disable or reduce notifications from your app.
- **Remove notifications that are no longer valid** (e.g., a weather warning that has been lifted, an email that has been read).
- Do not rely solely on notifications to communicate something — the app UI itself must also reflect the same information.

### 33.3 Notification Anatomy

| Element | Description |
|---|---|
| **App icon** | Identifies which app sent the notification. |
| **Title** | Short, concise summary of the event. Must be understandable on its own. Use **header capitalization**. |
| **Body** | Optional. One sentence of additional detail. Use **sentence capitalization**. |
| **Default action** | Triggered when the notification body is tapped — brings up the relevant screen in the app. |
| **Action buttons** | Up to 3 buttons for quick responses (Reply, Archive, Dismiss, etc.). |

### 33.4 Notification Action Buttons

- Only add action buttons when the action will be **frequently needed**.
- Actions must be **relevant** to the notification content.
- Actions must also be accessible from within the app — do not make notification buttons the only way to reach an action.
- Do not duplicate the default action as a button (e.g., do not add an "Open" button if the default tap already opens the app).

---

## 34. Feedback — Toasts & Snackbars

### 34.1 When to Use

Snackbars (Android's equivalent of GNOME Toasts) show brief, transient messages in response to a user action — while the app is open.

**Primary use cases:**
- Confirming that an action completed: *"Message sent"*
- Offering **Undo** after a destructive action: *"Item deleted" [Undo]*

Snackbars are **transient** — they auto-dismiss after a few seconds. Use **Banners** for persistent states.

Since snackbars are only shown within the app window, use **Notifications** for messages that need to be seen after the user leaves the app.

### 34.2 Guidelines

- Each snackbar should have a **short, simple message** (one line).
- Include an action button only when it is directly relevant to the message and likely to be useful. The most common action is **Undo**.
- Position snackbars at the **bottom of the screen**, horizontally centered. Do not anchor them to a specific element.
- Snackbar text uses the **informal heading style** (sentence case, brief, no period).
- Do not stack multiple snackbars — queue them if needed, showing one at a time.

---

## 35. Feedback — Banners & Info Bars

### 35.1 When to Use

A banner is a **persistent** in-app message strip shown at the top of the content area (below the app bar). It communicates an **ongoing state** that the user should be aware of.

Examples:
- *"Working offline"*
- *"This document is read-only"*
- *"Metered network — automatic updates paused"*

Do **not** use a banner for one-time events or short-lived states — use a Snackbar/Toast instead.

### 35.2 Guidelines

- Banners are **deliberately attention-grabbing**. Only use them for important, persistent states.
- Banner title should be **short, factual, and direct**, written using the **informal heading style** (sentence case). Avoid lengthy explanations.
- One optional action button may be included.
- Banners remain visible until the state they describe is resolved or the user dismisses them.

---

## 36. Feedback — Progress Bars

### 36.1 When to Use

Progress bars indicate how much of a task has been completed. Use them for tasks that take **more than ~30 seconds**. For shorter tasks, a spinner is usually sufficient.

### 36.2 The Bar

- The bar should indicate the **proportion of the task completed** (determinate progress).
- If the remaining time can be estimated accurately, show it.
- If the total duration is not known, use an **indeterminate** (animated) bar — but limit this to the minimum duration possible.
- If progress stops at 100% while cleanup runs, show *"Almost done…"* rather than holding at 99%.

### 36.3 Progress Text

- Display accompanying text describing progress. Examples:
  - *"13 of 19 images processed"*
  - *"12.1 of 30 MB downloaded"*
  - *"About 3 minutes remaining"*
- Use *"about"* when the time is an estimate.

### 36.4 Multiple Subtasks

- For simultaneous subtasks, show a **single combined progress bar** rather than individual bars.
- Show individual progress only if it is genuinely useful for the user to track separate subtasks (e.g., a download manager).

### 36.5 Thin Progress Bar

For background tasks where text isn't needed, use a **thin linear progress indicator** at the top of the screen (below the app bar). This is a standard Material Design pattern.

### 36.6 General Guidelines

- For long or destructive operations, provide **Pause** and/or **Cancel** buttons.
- Display progress inline, close to the content being processed. Avoid separate progress windows.

---

## 37. Feedback — Spinners / Loading Indicators

A spinner (circular progress indicator) indicates that the app is busy.

### 37.1 When to Use

- Use spinners for tasks expected to take **less than ~30 seconds** when the precise duration is unknown.
- For tasks over ~30 seconds with a known duration, use a **progress bar** instead.

### 37.2 Guidelines

- Spinners should be positioned near the content they relate to (e.g., inside the view that is loading).
- Display a spinner only after a brief delay (~200–500ms) to avoid showing it for near-instant operations.
- Always pair a spinner with text or enough context so the user understands what is loading.

---

## 38. Feedback — Dialogs

### 38.1 Two Types of Dialog

#### Alert Dialogs

Present a message or question with 1–3 response buttons. Use alert dialogs only when it is **essential** that the user sees and responds to the message before continuing.

Alert dialogs are disruptive — always consider alternatives (inline validation, Snackbars, undoable actions) before using one.

**Confirmation dialogs** (a specific type of alert dialog) ask the user to confirm a destructive action. Guidelines:

- **Prefer Undo over confirmation.** Users often habitually click through confirmation dialogs. Undo is less disruptive and more effective.
- When Undo is not possible, a confirmation dialog is appropriate. Make clear what will be deleted or destroyed.

**Error dialogs** present an error message with a single Close button.
- Avoid where possible — a Snackbar or inline error message is less disruptive for non-critical errors.

#### Action Dialogs

Present options and/or configuration before an action is carried out (e.g., a print dialog, a share sheet).

- Has an app bar / title bar with the action name.
- Has two buttons: an affirmative button (e.g., *Print*, *Share*, *Save*) and a *Cancel* button.
- Label the affirmative button with a **specific imperative verb** — not *OK* or *Done*.
- When configuration is required before the action is valid, **disable the affirmative button** until the user has provided the necessary input.
- Prefer inline controls in the main screen over action dialogs wherever possible — dialogs force a context switch.

### 38.2 General Dialog Guidelines

- **Never show a dialog unexpectedly.** Dialogs must only appear in direct response to a deliberate user action.
- Dialogs must always have a **parent screen** to which they are modal.
- When a dialog opens, focus the first meaningful interactive element.
- Button order: **Cancel on the left, affirmative on the right** (in LTR locales). This ensures the user sees and considers the ability to cancel.
- Bind `Enter` / `Return` to the affirmative button — except when the action is irreversible or destructive.
- Bind `Esc` to the cancel button (or the single dismiss button for single-button dialogs).

---

## 39. Feedback — Placeholder / Empty State Pages

### 39.1 When to Use

Placeholder pages fill a view that is empty but would normally contain content.

- **Illustration placeholders** (colorful graphic + heading + description): used for the **main view of an app when it is empty on first launch**. Only use this when the empty initial state is unavoidable.
- **Symbolic placeholders** (monochrome icon + heading): used for **other empty states** (empty search results, empty folders, empty albums).

### 39.2 Guidelines

- Always include a **heading** that communicates the empty state and provides guidance. Example: *Empty Folder*, *No Results for "search"*.
- Include a **description** with practical guidance where useful. Example: *Use the + button to add items.*
- Optionally include a **call-to-action button** (e.g., *Add Your First Item* using the suggested / filled button style).
- For **illustration placeholders** used in onboarding: use a rich, colorful image; use positive, upbeat text; this is a good opportunity to address the user directly and establish rapport.
- For **symbolic placeholders**: aim to be subtle, do not draw undue attention, use a neutral tone, use the default symbolic icon color.

---

## 40. Feedback — Tooltips

### 40.1 When to Use

Tooltips display on **long-press** (Android) or hover (desktop/Chromebook) to provide additional information about a control.

- **All icon buttons in the top app bar** must have tooltips (content descriptions that double as tooltips).
- Elsewhere, only add tooltips when they provide genuinely useful supplementary information.
- Do not rely on tooltips to communicate essential information — they are not always visible (touch-only devices, screen reader users).
- If you add a tooltip to one control in a container, add tooltips to **all** controls in that container.

### 40.2 Tooltip Text

Tooltip labels should be **short**, using **header capitalization**. They describe what the control does — not how to do it.

| Button | Good Tooltip | Bad Tooltip |
|---|---|---|
| Search icon | *Search* | *Tap to open the search bar* |
| Grid view icon | *Grid View* | *Switch to grid view* |
| Fullscreen icon | *Fullscreen* | *Show the current image in fullscreen mode* |
| Back button | *Back* | *Go back to the previous screen* |
| Primary menu | *Main Menu* | *Open options* |
| Secondary menu | *Document Menu* | *Options* |

When showing a tooltip for a control that already has a visible label, **do not repeat the label** — provide useful supplementary information or a rephrasing instead.

---

## Quick Reference: Do / Don't Summary

| Topic | Do | Don't |
|---|---|---|
| Simplicity | Focus on one use case per app | Try to satisfy every possible user |
| Destructive actions | Offer undo | Show a confirmation dialog by default |
| Dialogs | Use only in response to user action | Show unexpectedly |
| Buttons | Use imperative verbs, header caps | Use "OK", "Yes", "No" |
| Menus | 3–12 items, grouped by similarity | Nest submenus |
| Color | Pair with shape/text for meaning | Use color as the only differentiator |
| Notifications | Send only when genuinely useful | Notify for every minor event |
| Navigation depth | Maximum 2 levels deep | Create deeply nested hierarchies |
| Text fields | Prefer positive validation feedback | Show errors while the user is typing |
| Search | Live results, global, fuzzy matching | Wait for a Search button tap |
| Accessibility | Test with TalkBack, keyboard, high contrast | Treat accessibility as an afterthought |
| Touch targets | Minimum 48×48dp | Use small targets because "it looks better" |
| Typography | Use SP units, system font | Hard-code px sizes or custom fonts |
| Empty states | Always show a placeholder with guidance | Leave a blank white screen |
| App naming | 1–2 nouns, short, pronounceable | Use a "G" or platform prefix |

---

*Source: Adapted from the GNOME Human Interface Guidelines (developer.gnome.org/hig), translated and extended for Android development with Jetpack Compose and Material Design 3.*
