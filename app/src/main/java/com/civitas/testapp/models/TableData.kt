package com.civitas.testapp.models

data class TableRow(
    val name: String,
    val email: String,
    val role: String,
    val status: String,
    val joinDate: String
)

object TableData {
    val rows = listOf(
        TableRow("Alice Martin", "alice@example.com", "Admin", "Active", "2022-01-15"),
        TableRow("Bob Chen", "bob@example.com", "User", "Active", "2022-03-22"),
        TableRow("Carol White", "carol@example.com", "Editor", "Inactive", "2022-05-10"),
        TableRow("David Kim", "david@example.com", "User", "Active", "2022-07-08"),
        TableRow("Eve Torres", "eve@example.com", "Admin", "Active", "2022-09-14"),
        TableRow("Frank Johnson", "frank@example.com", "User", "Pending", "2022-11-01"),
        TableRow("Grace Lee", "grace@example.com", "Editor", "Active", "2023-01-20"),
        TableRow("Henry Park", "henry@example.com", "User", "Inactive", "2023-03-05"),
        TableRow("Iris Nguyen", "iris@example.com", "User", "Active", "2023-05-17"),
        TableRow("Jack Wilson", "jack@example.com", "Editor", "Active", "2023-07-22"),
        TableRow("Karen Brown", "karen@example.com", "Admin", "Active", "2023-09-30"),
        TableRow("Leo Davis", "leo@example.com", "User", "Pending", "2023-11-11"),
        TableRow("Mia Taylor", "mia@example.com", "User", "Active", "2024-01-08"),
        TableRow("Nate Anderson", "nate@example.com", "Editor", "Inactive", "2024-03-14"),
        TableRow("Olivia Moore", "olivia@example.com", "User", "Active", "2024-05-25"),
        TableRow("Paul Jackson", "paul@example.com", "User", "Active", "2024-07-19"),
        TableRow("Quinn Harris", "quinn@example.com", "Admin", "Active", "2024-09-03"),
        TableRow("Rachel Clark", "rachel@example.com", "Editor", "Pending", "2024-11-27"),
        TableRow("Sam Lewis", "sam@example.com", "User", "Active", "2025-01-15"),
        TableRow("Tina Walker", "tina@example.com", "User", "Inactive", "2025-03-08"),
    )
}
