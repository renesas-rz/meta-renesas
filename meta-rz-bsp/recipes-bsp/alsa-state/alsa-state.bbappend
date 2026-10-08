FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append = " \
	file://da7212.state \
	file://wm8978.state \
"

# The package content depends on the target machine.
PACKAGE_ARCH = "${MACHINE_ARCH}"

AUDIO_STATE_FILES = ""
AUDIO_CARD_IDS = ""

python __anonymous() {
    audio_by_machine = {
        "rzv2n-evk": (
                ("da7212.state", "sndrzv2n"),
        ),
        "rzv2h-evk": (
                ("da7212.state", "sndrzv2h"),
        ),
        "smarc-rzg3e": (
                ("da7212.state", "sndrzg3e"),
        ),
        "smarc-rzg3s": (
                ("da7212.state", "sndrzg3s"),
        ),
        "smarc-rzg3l": (
                ("da7212.state", "sndrzg3l"),
        ),
        "smarc-rzg2l": (
                ("wm8978.state", "rzssidaiwm8978h"),
        ),
        "smarc-rzg2lc": (
                ("wm8978.state", "rzssidaiwm8978h"),
        ),
        "smarc-rzg2ul": (
                ("wm8978.state", "rzssidaiwm8978h"),
        ),
        "smarc-rzv2l": (
                ("wm8978.state", "rzssidaiwm8978h"),
        ),
    }

    selections = audio_by_machine.get(d.getVar("MACHINE"), ())
    if selections:
        d.setVar(
            "AUDIO_STATE_FILES",
            " ".join(item[0] for item in selections)
        )

        d.setVar(
            "AUDIO_CARD_IDS",
            " ".join(item[1] for item in selections)
        )
}

do_install:append() {
    # Leave the original alsa-state installation unchanged on other machines.
    if [ -z "${AUDIO_STATE_FILES}" ]; then
        return
    fi

    if [ -z "${AUDIO_CARD_IDS}" ]; then
        bbfatal "No ALSA card ID configured for MACHINE=${MACHINE}"
    fi

    target_file="${D}${localstatedir}/lib/alsa/asound.state"

    install -d "${D}${localstatedir}/lib/alsa"

    rm -f "${target_file}"

    state_files="${AUDIO_STATE_FILES}"
    card_ids="${AUDIO_CARD_IDS}"

    for state_file in ${state_files}; do
        source_file="${WORKDIR}/${state_file}"

        if [ ! -f "${source_file}" ]; then
            bbfatal "ALSA state source file not found: ${source_file}"
        fi

        case "${card_ids}" in
            *" "*)
                card_id="${card_ids%% *}"
                card_ids="${card_ids#* }"
                ;;
            *)
                card_id="${card_ids}"
                card_ids=""
                ;;
        esac

        if [ -z "${card_id}" ]; then
            bbfatal "Missing ALSA card ID for ${state_file}"
        fi

        if ! sed -E \
            "s/^[[:space:]]*state\.[^[:space:]]+[[:space:]]*\{/state.${card_id} {/" \
            "${source_file}" >> "${target_file}"; then
            bbfatal "Failed to process ${source_file}"
        fi

    done

    if [ ! -s "${target_file}" ]; then
        bbfatal "Generated ALSA state file is empty: ${target_file}"
    fi
}
