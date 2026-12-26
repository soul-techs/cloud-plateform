
# ============================================================================
# myriade-web — Next.js multi-stage, non-root
# ============================================================================

# --- Stage 1 : build ---
FROM node:22-alpine3.24 AS build

WORKDIR /app

# Récupérer les correctifs Alpine
RUN apk upgrade --no-cache

# Installer les dépendances
COPY package*.json ./
RUN npm ci

# Copier le code et compiler
COPY . .
RUN npm run build

# Garder uniquement les dépendances de production
RUN npm prune --omit=dev


# --- Stage 2 : runtime ---
FROM node:22-alpine3.24 AS runtime

WORKDIR /app

ENV NODE_ENV=production

# Corriger les paquets système Alpine
RUN apk upgrade --no-cache

# Mettre à jour npm et ses dépendances internes, dont tar
RUN npm install --global npm@latest

# Vérifier la version de tar embarquée dans npm
RUN node -p "require('/usr/local/lib/node_modules/npm/node_modules/tar/package.json').version"

# Copier les artefacts
COPY --from=build --chown=node:node /app/.next ./.next
COPY --from=build --chown=node:node /app/public ./public
COPY --from=build --chown=node:node /app/package*.json ./
COPY --from=build --chown=node:node /app/node_modules ./node_modules

# Exécuter sans privilèges root
USER node

EXPOSE 3000

CMD ["npm", "start"]
