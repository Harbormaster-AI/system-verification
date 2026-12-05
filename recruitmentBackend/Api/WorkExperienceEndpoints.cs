
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class WorkExperienceEndpoints
{
    public static IEndpointRouteBuilder MapWorkExperienceEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/workExperience").WithTags("WorkExperiences");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignResume", AssignResume);
        group.MapPut("/unassignResume", UnassignResume);


        return app;
    }

    private static async Task<IResult> Create(
        WorkExperienceRequest request,
        IWorkExperienceService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToWorkExperience(request);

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
        WorkExperienceRequest request,
        IWorkExperienceService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToWorkExperience(request);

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
        IWorkExperienceService service,
        CancellationToken cancellationToken)
    {

        var workExperience = await service.Get(identifier, cancellationToken);
        return workExperience is null ? Results.NotFound() : Results.Ok(workExperience);
    }


    private static async Task<IResult> GetAll(
        IWorkExperienceService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(WorkExperienceResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IWorkExperienceService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignResume(
        AssociationRequest request,
        IWorkExperienceService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignResume(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignResume(
    AssociationRequest request,
    IWorkExperienceService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignResume(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static WorkExperience mapRequestToWorkExperience(WorkExperienceRequest request)
    {
        var model = new WorkExperience
        {
            Id = request.Id,
            CompanyName = request.CompanyName,
            JobTitle = request.JobTitle,
            StartDate = request.StartDate,
            EndDate = request.EndDate,
            Description = request.Description,
            EmploymentType = request.EmploymentType,
        };
        return model;
    }

}
