package utils;

import io.agentscope.core.ReActAgent;
import io.agentscope.core.agent.AgentBase;
import io.agentscope.core.agent.Event;
import io.agentscope.core.message.Msg;
import io.agentscope.core.message.MsgRole;
import io.agentscope.core.message.TextBlock;
import io.agentscope.core.model.DashScopeChatModel;
import reactor.core.publisher.Flux;

import java.util.List;


/**
 * ReActAgetn 工具类
 */
public class AgentUtils {
    /**
     * 创建ReActAgent的构造器
     * @param name
     * @param description
     * @return
     */
    public static ReActAgent.Builder getReActAgentBuilder(String name, String description) {
        return ReActAgent.builder()
                .name(name)
                .description(description)
                .model(DashScopeChatModel.builder()
                        .apiKey(System.getenv("aliApi-key"))
                        .modelName("qwen3-max")
                        .stream(true)
                        .build());
    }

    public static Flux<Event> streamResponse(AgentBase agent, String prompt){
        return agent.stream(
                Msg.builder()
                        //消息角色
                        .role(MsgRole.USER)
                        .content(List.of(
                                TextBlock.builder()
                                        .text(prompt)
                                        .build()
                        ))
                        .build()
        );
    }
}
