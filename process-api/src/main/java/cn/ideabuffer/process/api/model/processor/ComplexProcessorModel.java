package cn.ideabuffer.process.api.model.processor;

import cn.ideabuffer.process.api.model.Model;
import cn.ideabuffer.process.core.Processor;
import cn.ideabuffer.process.core.processors.ComplexProcessor;
import org.jetbrains.annotations.NotNull;

import java.io.Serial;

/**
 * @author sangjian.sj
 * @date 2020/06/20
 */
public class ComplexProcessorModel<R extends ComplexProcessor> extends ProcessorModel<R> {

    @Serial
    private static final long serialVersionUID = 2924440843573465231L;

    public ComplexProcessorModel(@NotNull R processor) {
        super(processor);
    }
}
