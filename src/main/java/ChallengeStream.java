/* (C)2024 */

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import mocks.CallCostObject;
import mocks.CallSummary;
import mocks.CardWinner;
import mocks.TotalSummary;

public class ChallengeStream {

    /**
     * One stack containing five numbered cards from 0-9 are given to both players. Calculate which hand has winning number.
     * The winning number is calculated by which hard produces the highest two-digit number.
     * <p>
     * calculateWinningHand([2, 5, 2, 6, 9], [3, 7, 3, 1, 2]) ➞ true
     * P1 can make the number 96
     * P2 can make the number 73
     * P1 win the round since 96 > 73
     * <p>
     * The function must return which player hand is the winner and the two-digit number produced. The solution must contain streams.
     *
     * @param player1 hand, player2 hand
     */
    public CardWinner calculateWinningHand(List<Integer> player1, List<Integer> player2) {
        var player1Hand = player1.stream()
                .sorted(Comparator.comparing((Integer i) -> i).reversed())
                .limit(2)
                .map(Object::toString)
                .collect(Collectors.joining(""));

        var player2Hand = player2.stream()
                .sorted(Comparator.comparing((Integer i) -> i).reversed())
                .limit(2)
                .map(Object::toString)
                .collect(Collectors.joining(""));

        int player1Total = Integer.parseInt(player1Hand);
        int player2Total = Integer.parseInt(player2Hand);

        return new CardWinner(
                player1Total == player2Total ? "TIE" : player1Total > player2Total ? "P1" : "P2",
                Math.max(player1Total, player2Total)
        );
    }

    /**
     * Design a solution to calculate what to pay for a set of phone calls. The function must receive an
     * array of objects that will contain the identifier, type and duration attributes. For the type attribute,
     * the only valid values are: National, International and Local
     * <p>
     * The criteria for calculating the cost of each call is as follows:
     * <p>
     * International: first 3 minutes $ 7.56 -> $ 3.03 for each additional minute
     * National: first 3 minutes $ 1.20 -> $ 0.48 per additional minute
     * Local: $ 0.2 per minute.
     * <p>
     * The function must return the total calls, the details of each call (the detail received + the cost of the call)
     * and the total to pay taking into account all calls. The solution must be done only using streams.
     *
     * @param {Call[]} calls - Call's information to be processed
     * @returns {CallsResponse}  - Processed information
     */
    public TotalSummary calculateCost(List<CallCostObject> costObjectList) {
        var costObjectListStream = costObjectList.stream()
                .filter(
                        call -> call.getType().equals("International")
                                || call.getType().equals("National")
                                || call.getType().equals("Local")
                )
                .map(callCostObject -> new CallSummary(
                        callCostObject,
                        Double.parseDouble(String.format("%.2f", calculateTotalCost(callCostObject.getType(), callCostObject.getDuration())))
                ))
                .toList();

        return new TotalSummary(
                costObjectListStream,
                costObjectListStream.size(),
                costObjectListStream.stream()
                        .mapToDouble(CallSummary::getTotalCost)
                        .sum()
        );
    }

    public Double calculateTotalCost(String type, int duration) {
        int extraMinutes = 0;
        double chargeFirstThreeMinutes = 0, charPerExtraMinutes = 0;

        if (duration > 3 && !type.equals("Local")) {
            extraMinutes = duration - 3;
            duration = 3;
        }

        switch (type) {
            case "International":
                chargeFirstThreeMinutes = 7.56;
                charPerExtraMinutes = 3.03;
                break;
            case "National":
                chargeFirstThreeMinutes = 1.20;
                charPerExtraMinutes = 0.48;
                break;
            case "Local":
                chargeFirstThreeMinutes = 0.2;
                break;
        }

        return (duration * chargeFirstThreeMinutes) + (charPerExtraMinutes == 0 ? 0.0 : (extraMinutes * charPerExtraMinutes));
    }
}
