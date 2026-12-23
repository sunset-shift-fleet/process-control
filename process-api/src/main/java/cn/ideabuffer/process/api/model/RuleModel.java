package cn.ideabuffer.process.api.model;

import cn.ideabuffer.process.core.rules.Rule;
import org.jetbrains.annotations.NotNull;

import java.io.Serial;

/**
 * @author sangjian.sj
 * @date 2020/06/20
 */
public class RuleModel extends Model {
    @Serial
    private static final long serialVersionUID = -2748699570608620180L;

    public RuleModel(@NotNull Rule rule) {
        super(rule);
    }

}
