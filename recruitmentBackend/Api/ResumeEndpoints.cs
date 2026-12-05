
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class ResumeEndpoints
{
    public static IEndpointRouteBuilder MapResumeEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/resume").WithTags("Resumes");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignCandidate", AssignCandidate);
        group.MapPut("/unassignCandidate", UnassignCandidate);

        group.MapPut("/addToExperiences", AddToExperiences);
        group.MapPut("/removeFromExperiences", RemoveFromExperiences);

        group.MapPut("/addToEducations", AddToEducations);
        group.MapPut("/removeFromEducations", RemoveFromEducations);

        group.MapPut("/addToCertifications", AddToCertifications);
        group.MapPut("/removeFromCertifications", RemoveFromCertifications);

        group.MapPut("/addToSkills", AddToSkills);
        group.MapPut("/removeFromSkills", RemoveFromSkills);


        return app;
    }

    private static async Task<IResult> Create(
        ResumeRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToResume(request);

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
        ResumeRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToResume(request);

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
        IResumeService service,
        CancellationToken cancellationToken)
    {

        var resume = await service.Get(identifier, cancellationToken);
        return resume is null ? Results.NotFound() : Results.Ok(resume);
    }


    private static async Task<IResult> GetAll(
        IResumeService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(ResumeResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IResumeService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignCandidate(
        AssociationRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignCandidate(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignCandidate(
    AssociationRequest request,
    IResumeService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignCandidate(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToExperiences(
        MultipleAssociationRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToExperiences(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromExperiences(
        MultipleAssociationRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromExperiences(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToEducations(
        MultipleAssociationRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToEducations(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromEducations(
        MultipleAssociationRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromEducations(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToCertifications(
        MultipleAssociationRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToCertifications(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromCertifications(
        MultipleAssociationRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromCertifications(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToSkills(
        MultipleAssociationRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToSkills(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromSkills(
        MultipleAssociationRequest request,
        IResumeService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromSkills(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static Resume mapRequestToResume(ResumeRequest request)
    {
        var model = new Resume
        {
            Id = request.Id,
            FileUrl = request.FileUrl,
            Summary = request.Summary,
            LastUpdated = request.LastUpdated,
        };
        return model;
    }

}
