package lotto.constant.message

enum class OutputMessage(val text: String) {
    GENERATED("%s개를 구매했습니다."),
    RESULT_TITLE("당첨통계\n---");

    override fun toString(): String {
        return text
    }
}