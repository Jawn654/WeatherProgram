//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main(args: Array<String>) {
    println("Hello World!")
    val temperature = Temperature()
    println("The current temperature in Cel is " + "${temperature.getTemp(TempType.CEL)}")
}