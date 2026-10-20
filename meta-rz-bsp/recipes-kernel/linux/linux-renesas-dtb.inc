# SPDX-License-Identifier: MIT
#
# Detect machine-specific DTBs from the Renesas DTS Makefile and expose
# them through KERNEL_DEVICETREE to the standard kernel-devicetree class.
#
# Each machine must define, in its machine.conf:
#
#   RENESAS_DTB_PREFIX = "<soc-id>-<board-name>"

RENESAS_DTB_PREFIX ?= ""
RENESAS_DTS_SUBDIR ?= "renesas"

# Dynamically build KERNEL_DEVICETREE from the Renesas DTS Makefile.
#
# sed:
#   Extract the right-hand side of dtb-* Makefile entries.
#
# tr:
#   Split whitespace-separated targets into individual lines.
#
# grep:
#   Keep only the base DTB and variant DTBs matching
#   RENESAS_DTB_PREFIX, excluding .dtbo targets.
#
# sed:
#   Prefix each DTB with RENESAS_DTS_SUBDIR to match the path
#   format expected by KERNEL_DEVICETREE.
#
# sort:
#   Remove duplicate entries and keep deterministic ordering.
RENESAS_DYNAMIC_DTBS = "$(sed -n \
        '/^[[:space:]]*dtb-/s/^[^=]*=[[:space:]]*//p' \
        '${S}/arch/${ARCH}/boot/dts/${RENESAS_DTS_SUBDIR}/Makefile' \
        | tr '[:space:]' '\n' \
        | grep -E '^${RENESAS_DTB_PREFIX}(\.dtb|-.*\.dtb)$' \
        | sed 's|^|${RENESAS_DTS_SUBDIR}/|' \
        | sort -u)"

KERNEL_DEVICETREE := "${@d.getVar('KERNEL_DEVICETREE') or d.getVar('RENESAS_DYNAMIC_DTBS')}"
