# Myriade Cloud Platform

## Architecture
- Frontend Next.js (myriade-web)
- API Spring Boot (myriade-api)
- PostgreSQL 16 (postgres)
- Ingress nginx + TLS auto-signé
- ArgoCD (GitOps)

## Déploiement
1. `kind create cluster --config kind-config.yaml`
2. `kubectl apply -f https://.../ingress-nginx/deploy.yaml`
3. Créer les Secrets (postgres-secret, myriade-api-secret)
4. `kubectl apply -f k8s/base/argocd-application.yaml`
5. ArgoCD synchronise automatiquement

## Accès
- Frontend : https://myriade.local/
- API : https://myriade.local/api/
- ArgoCD : https://argocd.myriade.local/

## Pièges connus
- `rewrite-target` global casse les chunks → deux Ingress séparés
- `:latest` + `kind load` → `rollout restart` obligatoire
- Secrets non commités → `.example.yaml` + `kubectl create secret`