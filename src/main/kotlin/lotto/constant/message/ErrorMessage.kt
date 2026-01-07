package lotto.constant.message

enum class ErrorMessage(val text: String) {
    INVALID_PRICE("구입 금액은 1000 단위 이어야 합니다."),
    NUMBER_COUNT("당첨 번호는 6개이어야 합니다."),
    NUMBER_ARRANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    NUMBER_DUPLICATE("당첨 번호는 중복되지 않아야 합니다."),
    BONUS_NUMBER_FORMAT("숫자만 입력해주세요.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}