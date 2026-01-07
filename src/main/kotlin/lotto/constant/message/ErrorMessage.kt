package lotto.constant.message

enum class ErrorMessage(val text: String) {
    INVALID_PRICE("구입 금액은 1000 단위 이어야 합니다.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}