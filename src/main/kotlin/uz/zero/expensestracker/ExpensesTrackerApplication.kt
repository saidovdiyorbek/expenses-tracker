package uz.zero.expensestracker

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ExpensesTrackerApplication

fun main(args: Array<String>) {
    runApplication<ExpensesTrackerApplication>(*args)
}
