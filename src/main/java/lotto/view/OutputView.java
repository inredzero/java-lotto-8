package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.Lottos;
import lotto.domain.Result;

import java.util.Map;

public class OutputView {
    public void printLottos(Lottos purchasedLottos) {
        System.out.println();
        System.out.printf("%d개를 구매했습니다.%n", purchasedLottos.size());

        for (Lotto lotto : purchasedLottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }

        System.out.println();

    }

}
