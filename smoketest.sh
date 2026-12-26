#!/bin/bash
# Starts Minecraft headless for each given version, asking for Vulkan, once without the mod (must
# run on Vulkan, or the check proves nothing) and once with it (must run on OpenGL). Needs Xvfb and
# Mesa's software OpenGL and Vulkan drivers. Usage: ./smoketest.sh 26.4.1 26.2 ...
# BACKEND=default asks for the Default setting instead (Vulkan since 26.4, OpenGL before).
# Logs in build/smoketest/, screenshots in run/gametest-VERSION/screenshots/.
cd "$(dirname "$0")"
mkdir -p build/smoketest
if [ -z "$DISPLAY" ]; then
  Xvfb :97 -screen 0 1280x720x24 +extension GLX +extension RANDR +render -noreset >/dev/null 2>&1 &
  XVFB=$!
  export DISPLAY=:97
  sleep 2
fi
export LIBGL_ALWAYS_SOFTWARE=1
# 26.3+ creates its window through SDL; EGL finds a software OpenGL config where GLX may not
export SDL_VIDEO_FORCE_EGL=1
backend=${BACKEND:-vulkan}
status=0
check() { # version, log, text that must be in it
  if grep -qF "$3" "$2"; then echo "PASS $1: $3"; else echo "FAIL $1: no \"$3\" ($2)"; status=1; fi
}
for v in "$@"; do
  log=build/smoketest/$v
  if [ "$backend" = vulkan ] || [[ "$v" == 26.4* ]]; then
    timeout ${SMOKE_TIMEOUT:-600} ./gradlew ":$v:runGametest" -Pcontrol -Pbackend=$backend --no-parallel -q > "$log-without.log" 2>&1
    check "$v without the mod" "$log-without.log" "running on Vulkan"
  fi
  timeout ${SMOKE_TIMEOUT:-600} ./gradlew ":$v:runGametest" -Pbackend=$backend --no-parallel -q > "$log.log" 2>&1
  check "$v with the mod" "$log.log" "running on OpenGL"
  check "$v with the mod" "$log.log" "[opengl smoke test] OK"
done
[ -n "$XVFB" ] && kill $XVFB
exit $status
