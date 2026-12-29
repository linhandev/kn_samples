package probe

import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.compiler.plugin.AbstractCliOption
import org.jetbrains.kotlin.compiler.plugin.CliOption
import org.jetbrains.kotlin.compiler.plugin.CommandLineProcessor
import org.jetbrains.kotlin.compiler.plugin.CompilerPluginRegistrar
import org.jetbrains.kotlin.compiler.plugin.ExperimentalCompilerApi
import org.jetbrains.kotlin.config.CompilerConfiguration
import org.jetbrains.kotlin.config.CompilerConfigurationKey
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.types.impl.IrSimpleTypeImpl

private val ProbeModeKey = CompilerConfigurationKey<String>("probe mode")

@OptIn(ExperimentalCompilerApi::class)
class ProbeCommandLineProcessor : CommandLineProcessor {
    override val pluginId: String = "probe"
    override val pluginOptions: Collection<AbstractCliOption> = listOf(
        CliOption(
            optionName = "mode",
            valueDescription = "raw|foreign",
            description = "which out-of-scope type parameter to inject",
            required = false,
            allowMultipleOccurrences = false
        )
    )

    override fun processOption(option: AbstractCliOption, value: String, configuration: CompilerConfiguration) {
        configuration.put(ProbeModeKey, value)
    }
}

class ProbeIrGenerationExtension(private val mode: String) : IrGenerationExtension {
    override fun generate(moduleFragment: IrModuleFragment, pluginContext: IrPluginContext) {
        System.err.println("IRPROBE-APPLIED mode=$mode module=${moduleFragment.name}")
        val declarations = moduleFragment.files.flatMap { it.declarations }
        val box = declarations.filterIsInstance<IrClass>().firstOrNull { it.name.asString() == "Box" } ?: return
        val targetName = if (mode == "foreign") "probe_foreign_param" else "probe_raw_param"
        val function = declarations.filterIsInstance<IrSimpleFunction>()
            .firstOrNull { it.name.asString() == targetName } ?: return
        val parameter = function.parameters.first { it.name.asString() == "x" }
        parameter.type = if (mode == "foreign") {
            IrSimpleTypeImpl(box.typeParameters.first().symbol, false, emptyList(), emptyList())
        } else {
            IrSimpleTypeImpl(box.symbol, false, emptyList(), emptyList())
        }
    }
}

@OptIn(ExperimentalCompilerApi::class)
class ProbeRegistrar : CompilerPluginRegistrar() {
    override val pluginId: String = "probe"
    override val supportsK2: Boolean = true

    override fun ExtensionStorage.registerExtensions(configuration: CompilerConfiguration) {
        IrGenerationExtension.registerExtension(
            ProbeIrGenerationExtension(configuration.get(ProbeModeKey) ?: "raw")
        )
    }
}
