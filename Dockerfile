FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

# Copy all experiment folders into the image
COPY EXPERIMENT-* ./

# Create a lightweight runtime runner script that compiles to /tmp/out
# without modifying the original source files and preserves stdin/exit code.
RUN printf '%s\n' \
  '#!/usr/bin/env bash' \
  'set -uo pipefail' \
  'EXPERIMENT="${1:-EXPERIMENT-1}"' \
  'shift || true' \
  'TARGET_DIR="/app/${EXPERIMENT}"' \
  'if [ ! -d "${TARGET_DIR}" ] || [ ! -f "${TARGET_DIR}/Main.java" ]; then' \
  '  echo "Error: Experiment folder \"${EXPERIMENT}\" or \"${TARGET_DIR}/Main.java\" not found." >&2' \
  '  echo "Available experiments:" >&2' \
  '  ls -1d /app/EXPERIMENT-* 2>/dev/null | xargs -n1 basename >&2' \
  '  exit 1' \
  'fi' \
  'OUT_DIR="/tmp/java-out/${EXPERIMENT}"' \
  'rm -rf "${OUT_DIR}" && mkdir -p "${OUT_DIR}"' \
  'if ! javac -d "${OUT_DIR}" "${TARGET_DIR}/Main.java"; then' \
  '  echo "Compilation failed for ${EXPERIMENT}/Main.java" >&2' \
  '  exit 1' \
  'fi' \
  'exec java -cp "${OUT_DIR}" Main "$@"' \
  > /usr/local/bin/run-experiment.sh && \
  chmod +x /usr/local/bin/run-experiment.sh && \
  useradd -m -u 10001 appuser && \
  mkdir -p /tmp/java-out && \
  chown -R appuser:appuser /tmp/java-out

USER appuser

ENTRYPOINT ["/usr/local/bin/run-experiment.sh"]
CMD ["EXPERIMENT-1"]
