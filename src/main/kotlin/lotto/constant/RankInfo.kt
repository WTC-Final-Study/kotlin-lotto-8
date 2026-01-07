package lotto.constant

enum class RankInfo(val rank: Int, val prize: Int, val count: Int) {
    FIRST(1, 2_000_000_000, 6),
    SECOND(2, 30_000_000, 5),
    THIRD(3, 1_500_000, 5),
    FOURTH(4, 50_000, 4),
    FIFTH(5, 5_000, 3)
}