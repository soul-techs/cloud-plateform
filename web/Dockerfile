# myriade-web — Next.js multi-stage, non-root (à placer dans web/)
# Prérequis : output: 'standalone' dans next.config

# --- Stage 1 : build ---
FROM node:22-alpine3.24 AS build
WORKDIR /app
RUN apk upgrade --no-cache

COPY package*.json ./
RUN npm ci

COPY . .
RUN npm run build

# --- Stage 2 : runtime ---
FROM node:22-alpine3.24 AS runtime
WORKDIR /app

ENV NODE_ENV=production \
    HOSTNAME=0.0.0.0 \
    PORT=3000

# Correctifs Alpine, puis suppression de npm (et de son tar), Corepack et Yarn
RUN apk upgrade --no-cache \
 && rm -rf /usr/local/lib/node_modules/npm \
           /usr/local/lib/node_modules/corepack \
           /usr/local/bin/npm /usr/local/bin/npx /usr/local/bin/corepack \
           /usr/local/bin/yarn /usr/local/bin/yarnpkg /opt/yarn-*

COPY --from=build --chown=node:node /app/.next/standalone ./
COPY --from=build --chown=node:node /app/.next/static ./.next/static
COPY --from=build --chown=node:node /app/public ./public

USER node
EXPOSE 3000
CMD ["node", "server.js"]