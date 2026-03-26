package com.civitas.testapp.models

data class ScreenItem(
    val label: String,
    val routeName: String,
    val navigationId: Int
)

data class CategoryItem(
    val category: String,
    val icon: String,
    val items: List<ScreenItem>
)

object NavigationConfig {
    val categories = listOf(
        CategoryItem("Elements", "\u25CE", listOf(
            ScreenItem("Buttons", "buttons", 0),
            ScreenItem("Radio Buttons", "radiobuttons", 0),
            ScreenItem("Text Inputs", "textInputs", 0),
            ScreenItem("Checkboxes & Toggles", "checkboxes", 0),
            ScreenItem("Sliders", "sliders", 0),
            ScreenItem("Slider Indicator", "sliderIndicator", 0),
            ScreenItem("Drag Progress", "dragProgress", 0),
        )),
        CategoryItem("Forms", "\uD83D\uDCDD", listOf(
            ScreenItem("Submission Form", "forms", 0),
            ScreenItem("Dropdown", "dropDown", 0),
            ScreenItem("File Upload", "fileUpload", 0),
            ScreenItem("Autocomplete", "autocomplete", 0),
            ScreenItem("OTP Input", "otpInput", 0),
        )),
        CategoryItem("Alerts & Dialogs", "\uD83D\uDD14", listOf(
            ScreenItem("Alerts", "alerts", 0),
            ScreenItem("Modal", "modal", 0),
            ScreenItem("Toast", "toast", 0),
            ScreenItem("Tooltip & Popover", "tooltip", 0),
            ScreenItem("Drawer", "drawer", 0),
        )),
        CategoryItem("Widgets", "\uD83D\uDCCA", listOf(
            ScreenItem("Tabs", "tabs", 0),
            ScreenItem("Accordion", "accordion", 0),
            ScreenItem("Progress", "progress", 0),
            ScreenItem("Table", "table", 0),
        )),
        CategoryItem("Interactions", "\uD83D\uDD00", listOf(
            ScreenItem("Sortable", "sortable", 0),
            ScreenItem("Draggable", "draggable", 0),
            ScreenItem("Droppable", "droppable", 0),
            ScreenItem("Tall Page", "tall", 0),
            ScreenItem("Loading States", "loading", 0),
            ScreenItem("Dynamic Form", "dynamicForm", 0),
        )),
        CategoryItem("Media", "\uD83D\uDDBC\uFE0F", listOf(
            ScreenItem("Image Gallery", "gallery", 0),
            ScreenItem("Carousel", "carousel", 0),
            ScreenItem("Product Carousel", "productCarousel", 0),
        )),
        CategoryItem("Auth & State", "\uD83D\uDD10", listOf(
            ScreenItem("Login Form", "loginForm", 0),
            ScreenItem("Counter", "piniaCounter", 0),
        )),
        CategoryItem("Edge Cases", "\u26A1", listOf(
            ScreenItem("Long List", "longList", 0),
            ScreenItem("Multi-step Form", "multistep", 0),
            ScreenItem("State Viewer", "stateViewer", 0),
        )),
    )
}
