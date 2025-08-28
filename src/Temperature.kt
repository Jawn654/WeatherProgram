class Temperature {
    private var currentTemp: Double = 0.0

    fun getTemp(type: TempType) =
        when (type) {
            TempType.FAR -> getTempInFar()
            TempType.CEL -> getTempInCel()
            else -> getTempInKel()
        }


    private fun getTempInCel() = currentTemp - 273.15

    private fun getTempInFar() = (9.0/5.0 * getTempInCel()) + 32

    private fun getTempInKel() = currentTemp

}