package lotto.constant.message

enum class OutputMessage(val text: String) {
    GENERATED("%s개를 구매했습니다.");

    override fun toString(): String {
        return text
    }
}