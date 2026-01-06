package com.example.scheduleapp.data

import java.time.LocalDate
import java.time.temporal.WeekFields

data class DaySchedule(
    val dayName: String,
    val lessons: List<Lesson>
)

fun generateWeekSchedule(): List<DaySchedule> {
    return listOf(
        DaySchedule("Понедельник", listOf(
            Lesson("БД", "18:20", "19:50", "Барабанщиков И.В.", "А-21"),
            Lesson("БД", "19:55", "21:25", "Барабанщиков И.В.", "А-21")
        )),
        DaySchedule("Вторник", listOf(
            Lesson("УП", "18:20", "19:50", "Воробьев В.И.", "А-21"),
            Lesson("УП", "19:55", "21:25", "Пущев А.А.", "А-21")
        )),
        DaySchedule("Среда", listOf(
            Lesson("БД", "18:20", "19:50", "Барабанщиков И.В.", "А-21"),
            Lesson("БД", "19:55", "21:25", "Барабанщиков И.В.", "А-21")
        )),
        DaySchedule("Четверг", listOf(
            Lesson("Разработка ПО", "18:20", "19:50", "Павличенков Е.А.", "А-21"),
            Lesson("Разработка ПО", "19:55", "21:25", "Павличенков Е.А.", "А-21")
        )),DaySchedule("Пятница", listOf(
            Lesson("Занятий нет", "-", "-", "-", "-")
            )),
        DaySchedule("Суббота", listOf(
            Lesson("Анализ данных", "8:00", "9:30", "Мирасов В.Ф.", "-"),
            Lesson("Тестирование ПО", "11:20", "12:50", "Булавин Р.С.", "132"),
            Lesson("Тестирование ПО", "13:15", "14:45", "Булавин Р.С.", "132"),
            Lesson("ТПП", "15:00", "16:30", "Веригин Н.В.", "132"),
            Lesson("ТПП", "16:40", "18:10", "Веригин Н.В.", "132")
        )),
        DaySchedule("Воскресенье", listOf(
            Lesson("Занятий нет", "-", "-", "-", "-")
            )),
        DaySchedule("Понедельник", listOf(
            Lesson("Тестирование ПО", "19:30", "21:00", "Булавин Р.С.", "132"),
        )),
        DaySchedule("Вторник", listOf(
            Lesson("УП", "18:20", "19:50", "Воробьев В.И.", "А-21"),
            Lesson("УП", "19:55", "21:25", "Пущев А.А.", "А-21")
        )),
        DaySchedule("Среда", listOf(
            Lesson("Занятий нет", "-", "-", "-", "-")
            )),
        DaySchedule("Четверг", listOf(
            Lesson("Разработка ПО", "18:20", "19:50", "Павличенков Е.А.", "А-21"),
            Lesson("Разработка ПО", "19:55", "21:25", "Павличенков Е.А.", "А-21")
        )),DaySchedule("Пятница", listOf(
            Lesson("Экономика ПрИ", "15:00", "16:30", "Ткач Е.С.", "115"),
            Lesson("Экономика ПрИ", "16:40", "18:10", "Ткач Е.С.", "115"),
            )),
        DaySchedule("Суббота", listOf(
            Lesson("Анализ данных", "8:00", "9:30", "Мирасов В.Ф.", "-"),
            Lesson("БД", "13:15", "14:45", "Барабанщиков И.В.", "132"),
            Lesson("ТПП", "15:00", "16:30", "Веригин Н.В.", "132"),
            Lesson("ТПП", "16:40", "18:10", "Веригин Н.В.", "132")
        )),
        DaySchedule("Воскресенье", listOf(
            Lesson("Занятий нет", "-", "-", "-", "-"))),

    )
}

fun generateTodaySchedule(): List<DaySchedule> {
    var today = LocalDate.now().dayOfWeek.value
    val weekNum = LocalDate.now()
        .get(WeekFields.ISO.weekOfWeekBasedYear())
    if (weekNum % 2 != 0){
        today += 7
    }

    return listOf(generateWeekSchedule()[today-1])
}