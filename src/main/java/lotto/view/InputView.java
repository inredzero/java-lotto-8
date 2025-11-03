package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;

import java.util.Arrays;
import java.util.List;

public class InputView {

    public int inputLottoMoney() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = Console.readLine().trim();

                int money = Integer.parseInt(input);

                if (money < 1000 || money % 1000 != 0) {
                    throw new IllegalArgumentException("구입금액은 1,000원 단위여야 합니다.");
                }

                return money; // 유효하면 반환
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }


}
