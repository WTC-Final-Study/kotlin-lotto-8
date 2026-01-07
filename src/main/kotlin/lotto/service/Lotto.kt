package lotto.service

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
    }

    fun getWinningNumbers() = numbers

    // TODO: 추가 기능 구현
}