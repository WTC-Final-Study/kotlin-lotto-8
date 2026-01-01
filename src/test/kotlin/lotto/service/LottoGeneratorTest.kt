package lotto.service

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class LottoGeneratorTest {

    @Test
    fun `로또 번호 6개가 생성된다`() {
        LottoGenerator.generateLotto(1000)
        assertTrue {
            LottoGenerator.getGenerateNumbers().first().numbers.size == 6
        }
    }

    @Test
    fun `중복되지 않는 로또 번호 6개가 생성된다`() {
        LottoGenerator.generateLotto(10000)
        assertTrue {
            LottoGenerator.getGenerateNumbers().filter {
                it.numbers.size == it.numbers.toSet().size
            }.count() == 10
        }
    }
}