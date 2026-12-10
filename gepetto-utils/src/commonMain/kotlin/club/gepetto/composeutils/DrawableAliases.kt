package club.gepetto.composeutils

import org.jetbrains.compose.resources.DrawableResource

// Compatibility aliases for drawables whose duplicate files were removed from
// composeResources/drawable (SIZE_REDUCTION_PLAN.md §3.2). Each name returns its
// canonical resource, so existing callers keep compiling with no change.
// Do not add any of these file names back to composeResources/drawable: the
// generated accessor and the alias below would clash ("Conflicting declarations").

val Res.drawable.gepetto_plastickits: DrawableResource get() = Res.drawable.plastickits
val Res.drawable.gepetto_staticicon: DrawableResource get() = Res.drawable.staticmodel
val Res.drawable.gepetto_slotcaricon: DrawableResource get() = Res.drawable.slotcaricon
val Res.drawable.icon: DrawableResource get() = Res.drawable.slotcaricon
val Res.drawable.gepetto_train: DrawableResource get() = Res.drawable.train
val Res.drawable.gepettoicon: DrawableResource get() = Res.drawable.gepetto_icon
val Res.drawable.gepetto_poweroff: DrawableResource get() = Res.drawable.poweroff
val Res.drawable.gepetto_backarrow: DrawableResource get() = Res.drawable.backarrow
val Res.drawable.gepetto_close_white_x: DrawableResource get() = Res.drawable.close_white_x
val Res.drawable.chevronforward: DrawableResource get() = Res.drawable.gepetto_chevronforward
val Res.drawable.chevronbackward: DrawableResource get() = Res.drawable.gepetto_chevronbackward
val Res.drawable.gepetto_saveicon: DrawableResource get() = Res.drawable.saveicon
val Res.drawable.gepetto_saveicondark: DrawableResource get() = Res.drawable.saveicondark
val Res.drawable.gepetto_saveicondisabled: DrawableResource get() = Res.drawable.saveicondisabled
