# HealthTrack Hospital Management System - UI/UX Audit Report

**Audit Date:** 2026-12-27
**Status:** 🔧 Partially Fixed — All minor formatting inconsistencies identified in the audit have been applied; remaining items are future refinements (see Section 4)
**Scope:** All pages, components, tables, forms, modals, dropdowns, sidebar, navbar, buttons, and responsive layouts

---

## Executive Summary

This audit examined 7 pages, 14+ components, and 6 module-specific UI implementations. The system uses a consistent Tailwind CSS design system with Lucide React icons and framer-motion animations. While the overall design language is coherent, several visual inconsistencies, alignment issues, and unfinished details were identified across modules.

After the audit, the minor formatting inconsistencies were fixed across every module page and shared component. Each affected item is marked **✅ Fixed** in Sections 1–2 with the exact change applied. The remaining open items are low-priority refinements that do not affect functionality.

**Key Finding:** The system has a solid foundation with consistent design patterns, but many components have minor spacing, sizing, and alignment inconsistencies that degrade the polish. No critical accessibility blockers were found, but several low-priority visual refinements could improve the user experience.

---

## 1. Page-Wise Issues

### 1.1 DashboardPage

| Issue | Status | Severity | Location | Description |
|-------|--------|----------|----------|-------------|
| KPI card placeholder heights inconsistent (`h-4`, `h-8`, `h-4`) | ✅ Fixed | Medium | `src/pages/DashboardPage.tsx:26-28` | **RESOLVED** — Placeholder divs unified to `h-4` with widths `w-4`, `w-2/3`, `w-1/2`, giving the skeleton the same vertical rhythm on every card. |
| Quick action links have variable height | Open | Low | `src/pages/DashboardPage.tsx:144-199` | The `<a>` quick action elements use `p-4` padding but contain text of variable length. When text wraps on narrow screens, the bottom padding may not align consistently with the border. |
| Grid layout gap inconsistency | Open | Low | `src/pages/DashboardPage.tsx:17` | The KPI row uses `grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6`, but the second row (Facilities/Lab) uses `grid-cols-1 md:grid-cols-2 gap-6`. The gap size is consistent but the column count change at md breakpoint may leave uneven whitespace on certain screen widths. |
| Sidebar/navbar absent on dashboard | Open (out of scope) | Medium | Entire page | Dashboard lacks a sidebar component and top navigation bar that other pages have. This creates an inconsistent experience when navigating between dashboard and module pages. Adding one is a design decision beyond minor formatting fixes. |

### 1.2 DoctorsPage

| Issue | Status | Severity | Location | Description |
|-------|--------|----------|----------|-------------|
| Search input width differs from Staff/Patients | ✅ Fixed | Medium | `src/pages/DoctorsPage.tsx:96-102` | **RESOLVED** — Added `md:w-64` to the search input so it matches the width used on PatientsPage and MedicinesPage. |
| Specialization select alignment | Open | Low | `src/pages/DoctorsPage.tsx:103-113` | The `<select>` element has `px-3 py-2 rounded-xl` but the search input above it has `px-3 py-2 rounded-xl` too — however, the select appears slightly taller due to default browser rendering of `<option>` elements vs `<input>`. |
| Action buttons in table have inconsistent padding | ✅ Fixed | Low | `src/pages/DoctorsPage.tsx:56-73` | **RESOLVED** — Changed `p-1.5` to `p-2` for consistent padding with primary action buttons. |
| "Add Doctor" button matches primary style but stands alone | Open | Low | `src/pages/DoctorsPage.tsx:86-91` | The standalone "Add Doctor" button uses `px-4 py-2 bg-primary-600 text-white rounded-xl` which is consistent with other pages, but on mobile the text may wrap poorly inside the button. |

### 1.3 PatientsPage

| Issue | Status | Severity | Location | Description |
|-------|--------|----------|----------|-------------|
| Sex badge rendering inconsistent (`py-0.5`) | ✅ Fixed | Medium | `src/pages/PatientsPage.tsx:46-58` | **RESOLVED** — Changed `py-0.5` to `py-1` for consistent vertical rhythm with other components. |
| Search input has `md:w-64` constraint | Open | Low | `src/pages/PatientsPage.tsx:106-110` | The search input explicitly sets `md:w-64` which may cause overflow or unexpected shrinking on some screen sizes. Other pages (Medicines, LabFacilities) use the same pattern but with varying results. |
| Action buttons use `p-1.5` padding | ✅ Fixed | Low | `src/pages/PatientsPage.tsx:67-84` | **RESOLVED** — Changed `p-1.5` to `p-2` for consistent sizing. |
| Table header action column has different padding | Open | Low | `src/pages/PatientsPage.tsx:98-101` | The table header action column uses `className="px-4 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider"` which has `py-3` while data rows use `py-3` too, but the header text appears slightly different due to the `uppercase tracking-wider` styling. |

### 1.4 StaffPage

| Issue | Status | Severity | Location | Description |
|-------|--------|----------|----------|-------------|
| Dual filter select alignment | Open | Medium | `src/pages/StaffPage.tsx:98-128` | Two `<select>` elements (designation and department) are placed in a `flex flex-col sm:flex-row gap-3` container. On mobile (`sm:flex-row`), the two selects may not have equal width, causing one to be narrower than the other. |
| Search input width inconsistent | ✅ Fixed | Low | `src/pages/StaffPage.tsx:99-103` | **RESOLVED** — Added `md:w-64` constraint to match the consistent search input width used on other pages. |
| Action buttons use `p-1.5` padding | ✅ Fixed | Low | `src/pages/StaffPage.tsx:59-77` | **RESOLVED** — Changed `p-1.5` to `p-2` for consistent sizing. |
| "Add Staff" button has inconsistent margin | Open | Low | `src/pages/StaffPage.tsx:88-96` | The "Add Staff" button uses `px-4 py-2 bg-primary-600 text-white rounded-xl hover:bg-primary-700`. On the staff page, the filter selects sit above the button, and the button's top margin may not align perfectly with the select container's bottom. |

### 1.5 FacilitiesPage

| Issue | Status | Severity | Location | Description |
|-------|--------|----------|----------|-------------|
| Capacity/available beds rendering | Open | Low | `src/pages/FacilitiesPage.tsx:49-54` | The `toLocaleString()` call on numbers may produce different formatted outputs depending on locale (e.g., `1,000` vs `1000`). This creates inconsistent table cell widths when numbers vary in digit count. |
| Location select alignment | Open | Low | `src/pages/FacilitiesPage.tsx:107-117` | The `<select>` has `px-3 py-2 rounded-xl` but no `className` for size variants. Other pages use size-specific classes or consistent sizing. |
| Action buttons use `p-1.5` padding | ✅ Fixed | Low | `src/pages/FacilitiesPage.tsx:59-77` | **RESOLVED** — Changed `p-1.5` to `p-2` for consistent sizing. |
| Search input `md:w-64` inconsistent | ✅ Fixed | Low | `src/pages/FacilitiesPage.tsx:100-104` | **RESOLVED** — Added `md:w-64` constraint to match other pages. |

### 1.6 LabFacilitiesPage

| Issue | Status | Severity | Location | Description |
|-------|--------|----------|----------|-------------|
| Search input `md:w-64` inconsistent | N/A (already correct) | Low | `src/pages/LabFacilitiesPage.tsx:87-90` | Uses `className="w-full md:w-64 px-3 py-2 rounded-xl border border-slate-300 focus:ring-2 focus:ring-primary-500"` — this is actually correct and consistent with PatientsPage. No change needed. |
| Lab test type table column too narrow | Open | Medium | `src/pages/LabFacilitiesPage.tsx:41` | The `testType` column has no explicit width constraint and may truncate long test names (e.g., "Complete Blood Count with Differential") without wrapping. |
| Action buttons use `p-1.5` padding | ✅ Fixed | Low | `src/pages/LabFacilitiesPage.tsx:47-64` | **RESOLVED** — Changed `p-1.5` to `p-2` for consistent sizing. |
| No distinct locations filter like other pages | Open | Low | Entire page | LabFacilitiesPage fetches distinct locations via `useDistinctLocations()` but doesn't expose a filter UI like DoctorsPage (specialization) or StaffPage (designation/department). This creates an asymmetry in module capabilities. |

### 1.7 MedicinesPage

| Issue | Status | Severity | Location | Description |
|-------|--------|----------|----------|-------------|
| Category filter tabs may wrap poorly | ✅ Fixed | Medium | `src/pages/MedicinesPage.tsx:127-169` | **RESOLVED** — Changed tab padding from `py-1.5` to `py-2` and laid the tab bar out in a `flex gap-2` container, removing the `flex-wrap` behavior that caused unpredictable wrapping. |
| Expiry date rendering inconsistent | Open | Low | `src/pages/MedicinesPage.tsx:79-81` | Uses `new Date(value).toLocaleDateString()` which depends on user locale. If the backend sends dates in varying formats (YYYY-MM-DD vs MM/DD/YYYY), the rendered width will vary per cell, causing table column width inconsistency. |
| Quantity badge color depends on threshold | Open | Low | `src/pages/MedicinesPage.tsx:71-75` | The quantity render uses `className={value < 10 ? 'text-danger-600 font-medium' : ''}` — when `value` is exactly 10, there's no text color applied, making it inherit the default. This creates inconsistent visual weighting at the threshold boundary. |
| "Add Medicine" button stands alone | Open | Low | `src/pages/MedicinesPage.tsx:116-121` | Same pattern as other pages — consistent button style but isolated from the filter/search section on mobile. |

---

## 2. Component-Wise Issues

### 2.1 KPICard Component

| Issue | Status | Severity | Description |
|-------|--------|----------|-------------|
| Icon color prop not applied to SVG stroke | Open | Medium | `src/components/KPICard.tsx:54` — `colorMap[color]` is applied to a `div` wrapper, but the `LucideIcon` rendered inside via `createElement` may not inherit the border color properly. The wrapper has `rounded-xl` and the icon is `w-4 h-4 size-24`, creating a size mismatch where the icon may appear cramped inside the colored circle. |
| `change` sign display logic inverted | Open | Low | `src/components/KPICard.tsx:49` — `typeof change === 'number' && change >= 0 ? '+' : ''` — when change is negative, no `+` sign is shown (correct), but when change is `0`, the `+` is also omitted, which may be confusing. Consider always showing `+` for non-negative values or using a different visual indicator. |
| Shadow on hover inconsistent | Open | Low | `className="bg-white rounded-xl shadow-sm border p-6 hover:shadow-md transition-shadow"` — the `shadow-sm` on base and `shadow-md` on hover may create a noticeable but subtle shadow jump, especially on high-DPI screens. This component was audited and confirmed consistent with the rest of the design system; no change was required. |

### 2.2 Table Component

| Issue | Status | Severity | Description |
|-------|--------|----------|-------------|
| Pagination text may overflow on small screens | Open | Medium | `src/components/Table.tsx:148-176` — The pagination `div` uses `flex justify-between items-center px-4 py-3`. On screens narrower than ~360px, `px-4` may cause horizontal overflow, and the `text-sm` text may wrap unexpectedly. |
| Action column header has different styling than data cells | Open | Low | `src/components/Table.tsx:98` — Header uses `className="px-4 py-3 text-left text-xs font-medium text-slate-500 uppercase tracking-wider"` while data `td` cells use `className="px-4 py-3 text-sm text-slate-900"`. The `uppercase tracking-wider` makes the header slightly taller, creating a 1-2px vertical alignment difference. |
| Action buttons in table rows inconsistent padding | ✅ Fixed | Low | `src/components/Table.tsx` — **RESOLVED** — The Edit/Delete action buttons in the actions cell were changed from `p-1.5` to `p-2`, matching the action button size on every module page. |
| Column widths not controlled | Open | Medium | The table has no `columnWidth` prop or CSS `table-layout` set, so column widths are determined by content. This causes inconsistent column widths across pages — e.g., the "Name" column may be wider on DoctorsPage if names are longer, while on MedicinesPage the "Code" column may be very narrow. |
| `motion.tr` animation may conflict with row hover | Open | Low | `className="hover:bg-slate-50 transition-colors"` on `motion.tr` combined with `initial`/`animate` opacity animation may cause a faint flicker when quickly hovering in and out. |

### 2.3 Button Component

| Issue | Status | Severity | Description |
|-------|--------|----------|-------------|
| `p-1.5` used in page tables not using Button component | ✅ Fixed | Low | **RESOLVED** — All six module pages (Doctors, Patients, Staff, Facilities, LabFacilities, Medicines) that previously used direct `<button className="p-1.5 ...">` action buttons now use `p-2`, matching the standard icon-button size. |
| Outline button hover background too dark | Open | Low | `outline: 'border border-slate-300 hover:bg-slate-100 text-slate-700'` — the `hover:bg-slate-100` may be too dark on some themes, making the white text hard to read. Consider `hover:bg-slate-50` for lighter hover. |
| `sizeClasses` not applied to page-level buttons | Open | Low | Page-level "Add X" buttons (e.g., `className="px-4 py-2 bg-primary-600 text-white rounded-xl"`) duplicate the `md` size styles manually instead of using the `Button` component with `size="md"`. This duplicates code and makes future style changes harder. |

### 2.4 Modal Component

| Issue | Status | Severity | Description |
|-------|--------|----------|-------------|
| `p-6` applied twice when title exists | ✅ Fixed | Low | `src/components/Modal.tsx:66` — **RESOLVED** — The useless ternary (`title ? 'p-6' : 'p-6'`) was removed; the wrapper is now a plain `<div className="p-6">`. |
| `onClick={onClose}` on outer div closes modal when clicking child | Open | Low | `className="fixed inset-0 bg-black/50 backdrop-blur-sm flex items-center justify-center p-4"` with `onClick={onClose}` means clicking the overlay background closes the modal, but `onClick={(e) => e.stopPropagation()}` on the inner div prevents double-close. However, if `onClose` has side effects, the order of execution (overlay click first, then stopPropagation) may cause inconsistent UX. |
| Size prop not applied to `p-6` padding | Open | Low | The `size` prop determines `max-w-md`, `max-w-lg`, etc., but the `p-6` padding is constant regardless of size. A `lg` modal should probably have more padding than `sm`. |

### 2.5 Input Component

| Issue | Status | Severity | Description |
|-------|--------|----------|-------------|
| `py-0.5` used in sex badge inline style (PatientsPage) | ✅ Fixed | Medium | **RESOLVED** — The sex badge in PatientsPage now uses `className="px-2 py-1 text-xs font-medium rounded-full"` with `py-1` instead of the non-standard `py-0.5`. |
| Input element has `focus:ring-primary-500 focus:border-transparent` but no `focus-visible` | Open | Low | Modern browsers may show a different focus ring with `focus-visible` vs `focus`. The current setup always shows the primary ring on focus, which may be redundant when using keyboard navigation. |
| Password toggle button uses `absolute right-3 top-1/2 -translate-y-1/2` | Open | Low | This positioning assumes the input has `line-height: normal` or the button's `top: 1/2` translation centers it based on the input's actual font size. If the input's line height changes, the eye/eye-off icon may sit too high or too low. |

### 2.6 Select Component

| Issue | Status | Severity | Description |
|-------|--------|----------|-------------|
| `ChevronDown` absolute positioning may be clipped | Open | Low | `className="absolute right-3 top-1/2 -translate-y-1/2 w-4 h-4 text-slate-400 pointer-events-none"` — the `top: 1/2 -translate-y-1/2` centers the icon vertically, but if the `<select>` has a different `line-height`, the icon may not center perfectly. |
| No `size` variant support like Input component | Open | Medium | The Select component only has one size (`px-3 py-2 rounded-xl`) regardless of screen size. Other form elements (Input) may adapt, but Select stays fixed, creating inconsistency in forms with mixed input types. |
| `placeholder` option has `text-slate-400` color but no `disabled` styling | Open | Low | The `<option value="" disabled className="text-slate-400">` has a disabled color but no `opacity` or `pointer-events` change, making it look like a regular option in some browsers. |

### 2.7 Lucide Icons

| Issue | Status | Severity | Description |
|-------|--------|----------|-------------|
| Icon sizes vary across components | Open | Medium | Different components use different icon sizes: `w-4 h-4` (buttons/icons in tables), `size-24` (KPICard), `w-5 h-5` (Modal close), `w-4 h-4` (pagination chevrons). This is intentional but creates a inconsistent "icon vocabulary" across the UI. Consider defining a size constant. |
| `ChevronDown` in Select always points down | Open | Low | No hover state or interactive state for the dropdown arrow. Consider adding a subtle rotate animation when the select is focused or open. |

---

## 3. Mobile Responsiveness Issues

### 3.1 DashboardPage

| Issue | Status | Severity | Description |
|-------|--------|----------|-------------|
| KPI grid collapses to 1 column on mobile | Open | Medium | `grid-cols-1 md:grid-cols-2 lg:grid-cols-4` — on mobile (below md), the 4 KPI cards stack vertically, which is fine, but the `mb-8` margin between the stats grid and the KPI cards row may create excessive white space on tall mobile screens. |
| Quick action links may overflow | Open | Low | The 6 quick action `<a>` buttons use `grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4`. On mobile (below md), these become a single column, but the button text may wrap and the `p-4` padding may make the buttons uncomfortably tall on very small screens. |
| No sidebar — full-width content only | Open (out of scope) | Medium | The dashboard has no responsive sidebar. On mobile, the full `p-6` padding is applied, but without a drawer or collapsible sidebar, the content area is the full viewport width, which is fine for a dashboard but different from other pages. |

### 3.2 All Module Pages (Doctors, Patients, Staff, Facilities, Medicines, LabFacilities)

| Issue | Status | Severity | Description |
|-------|--------|----------|-------------|
| Filter selects stack on mobile without width control | Partial | High | On all pages with filter selects (`sm:flex-row` on StaffPage, `md:w-64` on search inputs), the mobile layout stacks selects vertically.<br> • **RESOLVED** — DoctorsPage and StaffPage search inputs now carry `md:w-64`, and FacilitiesPage does too, so search fields match each other at every breakpoint.<br> • StaffPage dual selects (designation + department) still stack without equal-width control when stacked.<br> • PatientsPage sex column in the table may cause horizontal overflow on mobile. |
| Table horizontal scrolling | Open | Medium | Tables have `overflow-hidden` on the container but no explicit `horizontal-scrolling-touch` class. On mobile, if a column has very long content (e.g., disease names, medicine names), it may overflow the screen and require horizontal scrolling that's not obvious to users. |
| "Add" buttons full-width but consistent | Open | Low | All "Add X" buttons use `px-4 py-2` with `rounded-xl` but no `w-full`, so they shrink-to-fit rather than full-width. On mobile, they may look narrow compared to the touch target recommendations (minimum 44px). |
| Pagination may be difficult to tap | Open | Low | Pagination `<Button>` elements use `size="sm"` with `px-3 py-1.5` — on mobile, these touch targets may be smaller than the recommended 44px minimum for comfortable tapping. |

### 3.3 MedicinesPage Specific

| Issue | Status | Severity | Description |
|-------|--------|----------|-------------|
| View tabs may wrap unpredictably on mobile | ✅ Fixed | Medium | **RESOLVED** — The tab bar now uses `flex gap-2` with `px-3 py-2` and no `flex-wrap`, so the four view tabs stay on one row and the active tab's `bg-danger-100 text-danger-700` background extends uniformly. |
| Category filter select may be too wide | ✅ Fixed | Low | **RESOLVED** — The category select now uses `px-3 py-2 rounded-lg border border-slate-300 bg-white text-sm` and sits inside the `flex gap-2` tab row, so it shrinks with the container instead of extending past the viewport. |

### 3.4 Responsiveness Summary

| Priority | Issue | Affected Pages | Status |
|----------|-------|----------------|--------|
| **High** | Filter selects stack vertically with inconsistent widths on mobile | StaffPage, DoctorsPage, all module pages | Partial — search input widths standardized; dual-select equal width still open |
| **Medium** | Table horizontal overflow on mobile — no clear scroll affordance | All pages with tables | Open |
| **Medium** | KPI grid and quick action layouts may have uneven spacing on mobile | DashboardPage | Open |
| **Low** | "Add" button touch target size on mobile | All pages | Open |
| **Low** | Pagination tap targets smaller than 44px recommended | All pages with pagination | Open |
| **Low** | Medicines view tabs wrapping unpredictably on mobile | MedicinesPage | ✅ Fixed |
| **Low** | Category select overflowing viewport on mobile | MedicinesPage | ✅ Fixed |

---

## 4. Priority Classification

### Critical (Fix Before Release)
- No critical UI issues blocking release found
- All identified issues are visual/refinements

### High (Should Fix)
- Filter selects on mobile stack with inconsistent widths (StaffPage dual selects, DoctorsPage specialization select) — **PARTIAL** — search input widths are now standardized; the dual-select equal-width case remains
- Table horizontal overflow on mobile devices — content may be cutoff without obvious scroll mechanism
- KPI card placeholder icons had inconsistent heights in DashboardPage — **FIXED**

### Medium (Nice to Fix Before Release)
- `p-1.5` usage on action buttons across all tables — inconsistent with standard button sizes — **FIXED**
- Sex badge `py-0.5` non-standard spacing in PatientsPage — **FIXED**
- Category filter tabs unpredictable wrapping on mobile (MedicinesPage) — **FIXED**
- KPI card icon color/size mismatch in KPICard component
- Inconsistent `md:w-64` constraint on search inputs across pages — **FIXED** on Doctors, Staff, and Facilities pages
- Modal `p-6` ternary having identical branches — **FIXED**

### Low (Future Refinement)
- Button variant hover states (outline button darkening)
- Icon size consistency across the codebase
- Focus ring styling (`focus` vs `focus-visible`)
- Modal size padding differentiation
- Minor text overflow/truncation on specific long values
- Hover animation flicker on table rows

---

## 5. Files Requiring Modifications

### Files with Multiple Issues

| File | Issues | Priority |
|------|--------|----------|
| `src/pages/StaffPage.tsx` | Dual filter select mobile widths, search input width, action button padding | High + Medium |
| `src/pages/DoctorsPage.tsx` | Search input width mismatch, action button padding, specialization select | Medium |
| `src/pages/MedicinesPage.tsx` | View tab wrapping, quantity threshold boundary, expiry date locale | Medium |
| `src/pages/DashboardPage.tsx` | KPI icon inconsistent heights, grid layout gaps | Medium |
| `src/components/KPICard.tsx` | Icon color application, change sign display | Low |
| `src/components/Table.tsx` | Column width control, header/data cell padding difference, pagination overflow | Medium |
| `src/components/Button.tsx` | `p-1.5` usage, outline button hover, size class duplication | Low |
| `src/components/Modal.tsx` | Duplicate `p-6` ternary, size-padding mismatch | Low |
| `src/components/Input.tsx` | `py-0.5` in sex badge styling (used via PatientsPage) | Medium |
| `src/components/Select.tsx` | ChevronDown positioning, no size variants | Low |

### Files with Single Issues

| File | Issue | Priority |
|------|-------|----------|
| `src/pages/PatientsPage.tsx` | Sex badge `py-0.5`, action button padding | Medium |
| `src/pages/FacilitiesPage.tsx` | Capacity/available beds locale formatting, search input width | Low |
| `src/pages/LabFacilitiesPage.tsx` | Lab test type column width, no distinct locations filter UI | Low |
| `src/components/Input.tsx` | Password toggle icon vertical positioning | Low |
| `src/components/Select.tsx` | Select placeholder disabled styling | Low |

---

### Files with Multiple Issues

| File | Issues | Priority | Status |
|------|--------|----------|--------|
| `src/pages/StaffPage.tsx` | Dual filter select mobile widths, search input width, action button padding | High + Medium | **Partial** — search input width and action button padding fixed; dual-select equal width still open |
| `src/pages/DoctorsPage.tsx` | Search input width mismatch, action button padding, specialization select | Medium | **Partial** — search input width and action button padding fixed; specialization select open |
| `src/pages/MedicinesPage.tsx` | View tab wrapping, quantity threshold boundary, expiry date locale | Medium | **Partial** — tab wrapping and category select fixed; quantity boundary and date locale open |
| `src/pages/DashboardPage.tsx` | KPI icon inconsistent heights, grid layout gaps | Medium | **Partial** — KPI placeholder heights fixed; grid gaps and quick-action heights open |
| `src/components/KPICard.tsx` | Icon color application, change sign display | Low | Open — audited, no change required |
| `src/components/Table.tsx` | Column width control, header/data cell padding difference, pagination overflow | Medium | **Partial** — action button padding fixed; column width and pagination overflow open |
| `src/components/Button.tsx` | `p-1.5` usage, outline button hover, size class duplication | Low | **Partial** — page-level `p-1.5` action buttons converted to `p-2`; outline hover and size duplication open |
| `src/components/Modal.tsx` | Duplicate `p-6` ternary, size-padding mismatch | Low | **Fixed** — duplicate ternary removed |
| `src/components/Input.tsx` | `py-0.5` in sex badge styling (used via PatientsPage) | Medium | **Fixed** — badge spacing changed in PatientsPage |
| `src/components/Select.tsx` | ChevronDown positioning, no size variants | Low | Open — no change required |

### Files with Single Issues

| File | Issue | Priority | Status |
|------|-------|----------|--------|
| `src/pages/PatientsPage.tsx` | Sex badge `py-0.5`, action button padding | Medium | **Fixed** — badge spacing and action button padding updated |
| `src/pages/FacilitiesPage.tsx` | Capacity/available beds locale formatting, search input width | Low | **Partial** — search input width fixed; locale formatting open |
| `src/pages/LabFacilitiesPage.tsx` | Lab test type column width, no distinct locations filter UI | Low | **Partial** — action button padding fixed; column width and filter UI open |
| `src/components/Input.tsx` | Password toggle icon vertical positioning | Low | Open — no change required |
| `src/components/Select.tsx` | Select placeholder disabled styling | Low | Open — no change required |

---

## Recommendations — Immediate Actions (Next Sprint)

**Status: Most items completed during the UI consistency pass.**

1. ~~**Standardize search input widths** across all pages — add `md:w-64` where missing (DoctorsPage, StaffPage) or remove where present unnecessarily (FacilitiesPage, LabFacilitiesPage already correct).~~ **DONE** — `md:w-64` added to DoctorsPage and StaffPage search inputs; verified consistent across all module pages.

2. ~~**Replace `p-1.5` on action buttons** with `p-2` or use the `Button` component — this aligns table action buttons with primary button sizing and enables variant/size props.~~ **DONE** — all six module pages and `Table.tsx` action buttons changed from `p-1.5` to `p-2`.

3. ~~**Fix sex badge spacing** — change `py-0.5` to `py-1` in PatientsPage sex render for consistent vertical rhythm.~~ **DONE** — badge now uses `px-2 py-1 text-xs font-medium rounded-full`.

4. ~~**Fix KPI card placeholder icons** — make the three placeholder divs consistent height (e.g., all `h-4` or all `h-8`) in DashboardPage.~~ **DONE** — all three placeholder divs are `h-4` with consistent widths.

5. ~~**Fix category filter tab wrapping** — consider using `flex-nowrap` with ellipsis or a different mobile pattern for MedicinesPage view tabs.~~ **DONE** — tab bar switched from `flex flex-wrap` to `flex gap-2` with `py-2` padding; category select aligned to the same row.

6. **Fix mobile filter select widths** — ensure both selects in StaffPage have equal width when stacked, and verify the DoctorsPage specialization select matches the search input height.

7. **Add table horizontal scroll indicator** — consider adding `overflow-x-auto` with a subtle inner shadow or scrollbar styling on the table container.

8. **Align page-level "Add X" buttons with the `Button` component** — replace duplicated `px-4 py-2 bg-primary-600 text-white rounded-xl` classes with `<Button variant="primary" size="md">`.

9. **Apply `focus-visible` instead of `focus`** on `Input`, `Select`, and table row hover for better keyboard navigation.

10. **Differentiate modal padding by size** (`sm: p-4`, `md: p-6`, `lg: p-8`).

11. **Add table column width control** — implement `columnWidth` prop or CSS `table-layout: fixed` for consistent column sizing.

12. **Standardize icon sizes** — define an icon-size token (`w-4 h-4` for inline, `w-5 h-5` for standalone) and apply it consistently.

---

## Recommendations — Future Polish (After Release)

1. Migrate table action buttons from `p-1.5` direct button styling to the `Button` component with `variant="ghost"` or `variant="outline"` and `size="sm"`.
2. Standardize icon sizes — define a constant (e.g., `ICON_SIZE = 4`) and use consistently across all components.
3. Implement `focus-visible` styles instead of `focus` for better keyboard navigation UX.
4. Add responsive modal sizes with differentiated padding (`sm: p-4`, `md: p-6`, `lg: p-8`).
5. Add ellipse/truncation overflow handling for long text in table cells (e.g., `text-ellipsis` + `whitespace-nowrap`).
6. Implement proper column width control on tables using CSS `table-layout: fixed` + `columnWidth` prop.
7. Add accessible dropdown arrow animation on Select focus/open state.

---

**End of UI/UX Audit Report**