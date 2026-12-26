# ============================================================================
# myriade-web — image Next.js multi-stage, non-root
# ============================================================================

# --- Stage 1 : build ---
FROM node:22-alpine AS build
WORKDIR /app

# Installer les dépendances (cache Docker si package*.json inchangé)
COPY package*.json ./
RUN npm ci

# Copier le code source et builder
COPY . .
RUN npm run build

# Retirer les devDependencies pour alléger le runtime
RUN npm prune --omit=dev

# --- Stage 2 : runtime ---
FROM node:24-alpine
WORKDIR /app
ENV NODE_ENV=production

# Copier les artefacts en tant que node:node (uid/gid 1000)
COPY --from=build --chown=node:node /app/.next ./.next
COPY --from=build --chown=node:node /app/public ./public
COPY --from=build --chown=node:node /app/package*.json ./
COPY --from=build --chown=node:node /app/node_modules ./node_modules

# Basculer en utilisateur non-root (uid 1000, déjà présent dans l'image node)
USER node

EXPOSE 3000
CMD ["npm", "start"]