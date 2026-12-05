
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class ApplicationStageHistoryEndpoints
{
    public static IEndpointRouteBuilder MapApplicationStageHistoryEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/applicationStageHistory").WithTags("ApplicationStageHistorys");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignApplication", AssignApplication);
        group.MapPut("/unassignApplication", UnassignApplication);


        return app;
    }

    private static async Task<IResult> Create(
        ApplicationStageHistoryRequest request,
        IApplicationStageHistoryService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToApplicationStageHistory(request);

        try
        {
            await service.Create(model, cancellationToken);
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }

        return Results.NoContent();
    }

    private static async Task<IResult> Update(
        ApplicationStageHistoryRequest request,
        IApplicationStageHistoryService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToApplicationStageHistory(request);

        try
        {
            var updated = await service.Update(model, cancellationToken);
            return updated ? Results.NoContent() : Results.NotFound();
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }
    }


    private static async Task<IResult> Get(
        IdentifierRequest identifier,
        IApplicationStageHistoryService service,
        CancellationToken cancellationToken)
    {

        var applicationStageHistory = await service.Get(identifier, cancellationToken);
        return applicationStageHistory is null ? Results.NotFound() : Results.Ok(applicationStageHistory);
    }


    private static async Task<IResult> GetAll(
        IApplicationStageHistoryService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(ApplicationStageHistoryResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IApplicationStageHistoryService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignApplication(
        AssociationRequest request,
        IApplicationStageHistoryService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignApplication(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignApplication(
    AssociationRequest request,
    IApplicationStageHistoryService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignApplication(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static ApplicationStageHistory mapRequestToApplicationStageHistory(ApplicationStageHistoryRequest request)
    {
        var model = new ApplicationStageHistory
        {
            Id = request.Id,
            ChangedAt = request.ChangedAt,
            Notes = request.Notes,
            Stage = request.Stage,
        };
        return model;
    }

}
