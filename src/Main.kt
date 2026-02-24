fun main() {
    val a = "2921187798"
    val map: HashMap<Int, Int> = hashMapOf()
    var sum = 0

    for (s in a) {
        val number: Int = s.toString().toInt()
        sum += number
        map[number] = map.getOrDefault(number, 0) + 1
    }

    println(sum)
    var score = sum

    for ((key, value) in map) {
        if (value < 2 || key == 0) continue
        val multiplier = key * value
        println("$key * $value = $multiplier")
        score *= multiplier
    }

    println(score)
}

// 497664
// 686880
// 967680 2229885956 9852
// 1741824 2921187798 