data class  Person(val name: String, val age: Int)
fun main() {
//    val alice = Person("Alice", 28)
//    println(alice.toString())
//    val bpb = Person( name = "bpb", age = 28)
//    println(bpb.toString())
    var day1 = Day.Tuesday
    println(day1.toString())
    for (day in Day.entries) println(day.toString())
}

enum class  Day(val value: Int)
{
    Monday(1),  Tuesday(2), Wednesday(3),
    Thursday(4), Friday(5), Saturday(6)
}
