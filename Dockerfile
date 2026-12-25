FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

# Copy all question folders into the image
COPY Question-* ./

# Create a lightweight runtime runner script that compiles to /tmp/out
# without modifying the original source files and preserves stdin/exit code.
RUN printf '%s\n' \
  '#!/usr/bin/env bash' \
  'set -uo pipefail' \
  'QUESTION="${1:-Question-01}"' \
  'shift || true' \
  'TARGET_DIR="/app/${QUESTION}"' \
  'if [ ! -d "${TARGET_DIR}" ] || [ ! -f "${TARGET_DIR}/Main.java" ]; then' \
  '  echo "Error: Question folder \"${QUESTION}\" or \"${TARGET_DIR}/Main.java\" not found." >&2' \
  '  echo "Available questions:" >&2' \
  '  ls -1d /app/Question-* 2>/dev/null | xargs -n1 basename >&2' \
  '  exit 1' \
  'fi' \
  'OUT_DIR="/tmp/java-out/${QUESTION}"' \
  'rm -rf "${OUT_DIR}" && mkdir -p "${OUT_DIR}"' \
  'if ! javac -d "${OUT_DIR}" "${TARGET_DIR}/Main.java"; then' \
  '  echo "Compilation failed for ${QUESTION}/Main.java" >&2' \
  '  exit 1' \
  'fi' \
  'exec java -cp "${OUT_DIR}" Main "$@"' \
  > /usr/local/bin/run-question.sh && \
  chmod +x /usr/local/bin/run-question.sh && \
  useradd -m -u 10001 appuser && \
  mkdir -p /tmp/java-out && \
  chown -R appuser:appuser /tmp/java-out

USER appuser

ENTRYPOINT ["/usr/local/bin/run-question.sh"]
CMD ["Question-01"]
