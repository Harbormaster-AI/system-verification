
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class ApplicationEndpoints
{
    public static IEndpointRouteBuilder MapApplicationEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/application").WithTags("Applications");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignCandidate", AssignCandidate);
        group.MapPut("/unassignCandidate", UnassignCandidate);
        group.MapPut("/assignRequisition", AssignRequisition);
        group.MapPut("/unassignRequisition", UnassignRequisition);
        group.MapPut("/assignJobPosting", AssignJobPosting);
        group.MapPut("/unassignJobPosting", UnassignJobPosting);
        group.MapPut("/assignRecruiter", AssignRecruiter);
        group.MapPut("/unassignRecruiter", UnassignRecruiter);
        group.MapPut("/assignAgencyRecruiter", AssignAgencyRecruiter);
        group.MapPut("/unassignAgencyRecruiter", UnassignAgencyRecruiter);
        group.MapPut("/assignResume", AssignResume);
        group.MapPut("/unassignResume", UnassignResume);
        group.MapPut("/assignOffer", AssignOffer);
        group.MapPut("/unassignOffer", UnassignOffer);

        group.MapPut("/addToInterviews", AddToInterviews);
        group.MapPut("/removeFromInterviews", RemoveFromInterviews);

        group.MapPut("/addToAssessments", AddToAssessments);
        group.MapPut("/removeFromAssessments", RemoveFromAssessments);

        group.MapPut("/addToBackgroundChecks", AddToBackgroundChecks);
        group.MapPut("/removeFromBackgroundChecks", RemoveFromBackgroundChecks);

        group.MapPut("/addToStageHistory", AddToStageHistory);
        group.MapPut("/removeFromStageHistory", RemoveFromStageHistory);

        group.MapPut("/addToCommunications", AddToCommunications);
        group.MapPut("/removeFromCommunications", RemoveFromCommunications);


        return app;
    }

    private static async Task<IResult> Create(
        ApplicationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToApplication(request);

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
        ApplicationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToApplication(request);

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
        IApplicationService service,
        CancellationToken cancellationToken)
    {

        var application = await service.Get(identifier, cancellationToken);
        return application is null ? Results.NotFound() : Results.Ok(application);
    }


    private static async Task<IResult> GetAll(
        IApplicationService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(ApplicationResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignCandidate(
        AssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignCandidate(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignCandidate(
    AssociationRequest request,
    IApplicationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignCandidate(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignRequisition(
        AssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignRequisition(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignRequisition(
    AssociationRequest request,
    IApplicationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignRequisition(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignJobPosting(
        AssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignJobPosting(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignJobPosting(
    AssociationRequest request,
    IApplicationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignJobPosting(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignRecruiter(
        AssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignRecruiter(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignRecruiter(
    AssociationRequest request,
    IApplicationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignRecruiter(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignAgencyRecruiter(
        AssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignAgencyRecruiter(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignAgencyRecruiter(
    AssociationRequest request,
    IApplicationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignAgencyRecruiter(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignResume(
        AssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignResume(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignResume(
    AssociationRequest request,
    IApplicationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignResume(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignOffer(
        AssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignOffer(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignOffer(
    AssociationRequest request,
    IApplicationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignOffer(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToInterviews(
        MultipleAssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToInterviews(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromInterviews(
        MultipleAssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromInterviews(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToAssessments(
        MultipleAssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToAssessments(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromAssessments(
        MultipleAssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromAssessments(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToBackgroundChecks(
        MultipleAssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToBackgroundChecks(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromBackgroundChecks(
        MultipleAssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromBackgroundChecks(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToStageHistory(
        MultipleAssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToStageHistory(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromStageHistory(
        MultipleAssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromStageHistory(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToCommunications(
        MultipleAssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToCommunications(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromCommunications(
        MultipleAssociationRequest request,
        IApplicationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromCommunications(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static Application mapRequestToApplication(ApplicationRequest request)
    {
        var model = new Application
        {
            Id = request.Id,
            ApplicationNumber = request.ApplicationNumber,
            SubmittedDate = request.SubmittedDate,
            Status = request.Status,
            Source = request.Source,
            CurrentStage = request.CurrentStage,
        };
        return model;
    }

}
