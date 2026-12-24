static LocalDate dueDate(LocalDate invoiced) {
    LocalDate due = invoiced.plusDays(30);
    while (due.getDayOfWeek() == DayOfWeek.SATURDAY || due.getDayOfWeek() == DayOfWeek.SUNDAY) {
        due = due.plusDays(1);
    }
    return due;
}
