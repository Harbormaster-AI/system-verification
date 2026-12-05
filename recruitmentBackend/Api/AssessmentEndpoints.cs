
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class AssessmentEndpoints
{
    public static IEndpointRouteBuilder MapAssessmentEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/assessment").WithTags("Assessments");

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
        AssessmentRequest request,
        IAssessmentService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToAssessment(request);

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
        AssessmentRequest request,
        IAssessmentService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToAssessment(request);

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
        IAssessmentService service,
        CancellationToken cancellationToken)
    {

        var assessment = await service.Get(identifier, cancellationToken);
        return assessment is null ? Results.NotFound() : Results.Ok(assessment);
    }


    private static async Task<IResult> GetAll(
        IAssessmentService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(AssessmentResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IAssessmentService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignApplication(
        AssociationRequest request,
        IAssessmentService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignApplication(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignApplication(
    AssociationRequest request,
    IAssessmentService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignApplication(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static Assessment mapRequestToAssessment(AssessmentRequest request)
    {
        var model = new Assessment
        {
            Id = request.Id,
            Score = request.Score,
            TakenAt = request.TakenAt,
            AssessmentType = request.AssessmentType,
            Status = request.Status,
        };
        return model;
    }

}
