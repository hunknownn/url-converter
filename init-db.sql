-- pgvector 확장 활성화
CREATE EXTENSION IF NOT EXISTS vector;

-- 확장이 설치되었는지 확인
SELECT * FROM pg_extension WHERE extname = 'vector';

-- 데이터베이스 설정
\echo 'pgvector extension installed successfully!'
