fun evenOrOdd(n: Int): String =
    if (n % 2 == 0) "Even" else "Odd"

fun multiplyByParity(n: Int): Int =
    if (n % 2 == 0) n * 4 else n * 5

fun makeNegative(n: Int): Int =
    if (n > 0) -n else n

fun centuryFromYear(year: Int): Int =
    (year + 99) / 100

fun findSmallest(nums: IntArray): Int =
    nums.minOrNull() ?: throw IllegalArgumentException("Array must not be empty")

fun twoLargest(nums: IntArray): IntArray {
    require(nums.size >= 2) { "Need at least 2 elements" }

    var max = Int.MIN_VALUE
    var second = Int.MIN_VALUE

    for (x in nums) {
        if (x >= max) {
            second = max
            max = x
        } else if (x > second) {
            second = x
        }
    }
    return intArrayOf(second, max).sortedArray()
}

fun countPositivesSumNegatives(nums: IntArray?): IntArray {
    if (nums == null || nums.isEmpty()) return intArrayOf()
    var posCount = 0
    var negSum = 0
    for (x in nums) {
        if (x > 0) posCount++ else if (x < 0) negSum += x
    }
    return intArrayOf(posCount, negSum)
}

fun countVowels(s: String): Int {
    val vowels = setOf('a', 'e', 'i', 'o', 'u', 'y')
    var cnt = 0
    for (ch in s.lowercase()) {
        if (ch in vowels) cnt++
    }
    return cnt
}

fun middleChars(s: String): String {
    val n = s.length
    require(n > 0) { "String must not be empty" }
    return if (n % 2 == 1) {
        s[n / 2].toString()
    } else {
        s.substring(n / 2 - 1, n / 2 + 1)
    }
}

fun multiplicationTable(n: Int): Array<IntArray> {
    require(n > 0) { "N must be positive" }
    return Array(n) { i ->
        IntArray(n) { j -> (i + 1) * (j + 1) }
    }
}

fun main() {
    println(evenOrOdd(2))
    println(multiplyByParity(3))
    println(makeNegative(1))
    println(centuryFromYear(1905))

    println(findSmallest(intArrayOf(34, 15, 88, 2)))
    println(twoLargest(intArrayOf(1, 5, 87, 45, 8, 8)).contentToString())

    println(
        countPositivesSumNegatives(intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -11, -12, -13, -14, -15))
            .contentToString()
    )

    println(countVowels("student"))
    println(middleChars("test"))
    println(middleChars("student"))

    val table = multiplicationTable(3)
    println(table.joinToString(prefix = "[", postfix = "]") { it.contentToString() })
}