package managerAgent.agents;


import data.ResponseSchema;
import io.agentscope.core.ReActAgent;
import io.agentscope.core.agent.Event;
import io.agentscope.core.model.StructuredOutputReminder;
import io.agentscope.core.plan.PlanNotebook;
import io.agentscope.core.tool.Toolkit;
import lombok.Getter;
import managerAgent.hook.PlanHook;
import managerAgent.plan.TripPlan;
import managerAgent.tool.RemoteAgentTool;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import utils.AgentUtils;
import utils.ToolUtils;


/**
 * 主管Agent
 */
@Component
@Getter
public class ManagerAgent {
    private final ReActAgent agent;

    /**
     * 构造方法创建主管智能体
     */
    public ManagerAgent() {
        //让agent自主分解任务和步骤执行
        TripPlan plan = new TripPlan();
        //计划对象
        PlanNotebook planNotebook = plan.getPlan();

        //远程智能体注册工具到工具包
        ToolUtils toolUtils = new ToolUtils();
        Toolkit toolkit = toolUtils.getToolkit(new RemoteAgentTool());

        agent = AgentUtils.getReActAgentBuilder(
                "ManagerAgent",
                "主管Agent"
        )
                .planNotebook(plan.getPlan())
                .hook(new PlanHook(planNotebook))
                .toolkit(toolkit)
                //结构化输出
                .structuredOutputReminder(StructuredOutputReminder.PROMPT)
                .build();
    }

    /**
     * agent运行方法
     */
    public ResponseSchema run(String prompt){
//        String prompt =
//                """
//                    帮我制定2026年五一,
//                    成都到西安3日游自驾游计划，
//                    请包含吃住行，天气，酒店，餐饮美食。
//
//                    - 从Nacos注册中心获取远程的Agent,
//                    - 把子任务分发给擅长处理相关任务的Agent
//                    - 每个子任务要注明调用的Agent
//
//                """;
        Flux<Event> stream = AgentUtils.streamResponse(agent, prompt);

        ResponseSchema result = stream
//                .doOnNext(msg -> System.out.println(msg.getMessage().getTextContent()))
                .blockLast()
                .getMessage()
                .getStructuredData(ResponseSchema.class);

        return result;
    }
}
