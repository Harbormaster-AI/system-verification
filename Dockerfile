FROM mcr.microsoft.com/dotnet/sdk:10.0 AS build

WORKDIR /src

COPY recruitmentBackend/Api.csproj recruitmentBackend/
RUN dotnet restore recruitmentBackend/Api.csproj

COPY recruitmentBackend/ recruitmentBackend/

RUN dotnet publish recruitmentBackend/Api.csproj \
    -c Release \
    -o /app/publish \
    /p:UseAppHost=false

FROM mcr.microsoft.com/dotnet/aspnet:10.0 AS final

WORKDIR /app

COPY --from=build /app/publish .

ENTRYPOINT ["dotnet", "Api.dll"]