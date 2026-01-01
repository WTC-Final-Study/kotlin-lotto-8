package lotto.constant.message

enum class ErrorMessage(val text: String) {
    INVALID_FORMAT("숫자만 입력해 주세요."),
    INVALID_PRICE("1000원 단위만 입력 가능합니다.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}