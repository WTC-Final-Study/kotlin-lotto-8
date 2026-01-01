package lotto.constant.message

enum class ErrorMessage(val text: String) {
    INVALID_FORMAT("숫자만 입력해 주세요."),
    INVALID_PRICE("1000원 단위만 입력 가능합니다."),
    INVALID_NUMBERS("입력 형식이 잘못되었습니다."),
    INVALID_NUMBERS_COUNT("당첨 번호는 6개만 입력해 주세요."),
    INVALID_DUPLICATE_NUMBER("당첨 번호는 중복될 수 없습니다."),
    INVALID_NUMBER_ARRANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    INVALID_BONUS_NUMBER("보너스 번호는 당첨 번호와 달라야 합니다.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}