# Project-specific R8 rules. Libraries used here (kotlinx.serialization, Room, Hilt,
# Media3) ship their own consumer rules; add rules below only when needed.


# Enums used as navigation route arguments are kept with @Keep at their declaration
# (Navigation resolves them by class name at runtime).
