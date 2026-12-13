package calc;

import br.com.personal.screenmatch.model.Title;

public class TimeCalculator {

    private int totalTime = 0;

    public int getTotalTime() {
        return totalTime;
    }

    public void add(Title title) {
        totalTime += title.getRuntimeInMinutes();
    }
}
