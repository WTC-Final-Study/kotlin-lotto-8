package lotto.constant.message

enum class OutputMessage(val text: String) {
    GENERATED("%s개를 구매했습니다."),
    RESULT_TITLE("당첨 통계\n---"),
    RANK("%s개 일치 (%s원) - %s개"),
    RANK_BONUS("%s개 일치, 보너스 볼 일치 (%s원) - %s개"),
    PROFIT("총 수익률은 %s%%입니다.");

    override fun toString(): String {
        return text
    }
}