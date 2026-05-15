package tripPlannerAgent.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

public class Calculate {
    @Tool(description = "对旅行预算、里程、时间等数字进行求和计算")
    public double sum(@ToolParam(description = "需要求和的数字列表") double[] numbers) {
        double total = 0;
        for (double number : numbers) {
            total += number;
        }
        return total;
    }
}
