package lotto.constant.message

enum class InputMessage(val text: String) {
    PRICE("구입금액을 입력해 주세요."),
    WINNING_NUMBERS("당첨 번호를 입력해 주세요."),
    BONUS_NUMBERS("보너스 번호를 입력해 주세요.");

    override fun toString(): String {
        return text
    }
}