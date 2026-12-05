FROM ruby:3.4.12-slim

WORKDIR /app


RUN apt-get update \
    && apt-get install -y --no-install-recommends \
       pkg-config \
       libyaml-dev \
       libpq-dev \
    && rm -rf /var/lib/apt/lists/*

COPY . .

ENV BUNDLE_PATH=vendor/bundle

RUN echo "=== BUNDLE CONFIG ===" \
    && cat .bundle/config \
    && echo "=== VENDOR BUNDLE ===" \
    && ls -la vendor/bundle/ruby/3.4.0 \
    && echo "=== RAILS GEM ===" \
    && ls -d vendor/bundle/ruby/3.4.0/gems/rails-* \
    && echo "=== RUBY ===" \
    && ruby --version \
    && echo "=== GEM HOME ===" \
    && gem env home \
    && echo "=== BUNDLE PATH ===" \
    && bundle config get path

ENV PORT=3000
EXPOSE 3000

RUN bundle check

RUN bundle exec ruby -e "require 'rails'; puts Rails.version"

RUN bundle exec ruby -e "require 'puma'; puts 'Puma loaded successfully'"
RUN bundle exec ruby -e "require 'pg'; puts PG.library_version"

CMD ["bundle", "exec", "rails", "server", "-b", "0.0.0.0", "-p", "3000"]