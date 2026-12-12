package org.cyclops.everlastingabilities.command.argument;

import org.cyclops.cyclopscore.config.extendedconfig.ArgumentTypeConfigCommon;
import org.cyclops.cyclopscore.init.IModBase;

/**
 * An argument type for an ability.
 * @author rubensworks
 */
public class ArgumentTypeAbilityConfig<M extends IModBase> extends ArgumentTypeConfigCommon<ArgumentTypeAbility, M> {
    public ArgumentTypeAbilityConfig(M mod) {
        super(mod, "ability", ArgumentTypeAbility.TYPE);
    }
}
