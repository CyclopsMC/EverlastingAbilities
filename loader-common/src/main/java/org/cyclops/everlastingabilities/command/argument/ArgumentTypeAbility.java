package org.cyclops.everlastingabilities.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.ParseContext;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.cyclops.everlastingabilities.api.AbilityTypes;
import org.cyclops.everlastingabilities.api.IAbilityType;

import java.util.concurrent.CompletableFuture;

/**
 * An argument type for an ability.
 * @author rubensworks
 */
public class ArgumentTypeAbility implements SerializableArgument<ArgumentTypeAbility.Input> {

    public static final ArgumentTypeAbility INSTANCE = new ArgumentTypeAbility();
    public static final SerializableArgument.Type<ArgumentTypeAbility> TYPE = SerializableArgument.singletonType(INSTANCE);

    private ArgumentTypeAbility() {
    }

    public static ArgumentType<Input> ability() {
        return INSTANCE.toBrigadier();
    }

    @Override
    public ArgumentTypeAbility.Input parse(StringReader reader, ParseContext context) throws CommandSyntaxException {
        Identifier id = Identifier.read(reader);
        return context.holderGetters()
                .get(ResourceKey.create(AbilityTypes.REGISTRY_KEY, id))
                .map(Input::new)
                .orElseThrow(() -> new SimpleCommandExceptionType(Component.translatable("chat.everlastingabilities.command.invalidAbility", id.toString())).create());
    }

    @Override
    public CompletableFuture<Suggestions> listSuggestions(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) {
        return context.getSource().suggestRegistryElements(context, AbilityTypes.REGISTRY_KEY, SuggestionContext.ElementSuggestionType.ELEMENTS, builder);
    }

    @Override
    public SerializableArgument.Type<ArgumentTypeAbility> type() {
        return TYPE;
    }

    public static record Input(Holder<IAbilityType> abilityType) {}

}
